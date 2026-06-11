package giannibussoletti;

import com.github.javafaker.Faker;
import giannibussoletti.entities.User;

import java.util.*;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class Main {
    // GESTIONE E CREAZIONE DI UN PROGETTO IN JAVA
    // ------------------APACHE MAVEN-------------
    // È uno strumento che la gestione delle dipendenze
    // Per il momento andremo a creare un progetto in Maven con degli archetypes
    // ovvero dei template che ci permettono di partire senza grosse configurazioni


    //------------GESTIONE DELLE DIPENDENZE--------
    // Se vogliamo aggiungere una dipendenza, andiamo sul file pom.xml
    // Aggiungamo le dipendenze tramite un pezzo di codice che troviamo sul sito di maven
    // https://mvnrepository.com/
    // <!-- Source: https://mvnrepository.com/artifact/com.github.javafaker/javafaker -->
    // <dependency>
    //      <groupId>com.github.javafaker</groupId>
    //      <artifactId>javafaker</artifactId>
    //      <version>1.0.2</version>
    //      <scope>compile</scope>
    // </dependency>
    public static void main(String[] args) {
        // STREAMS PARTE 2 - ELECTRIC BOOGALOO
        //---------------COLLECTORS-----------
        // Collectors.toList: Raccoglie gli elementi dello Stream in una lista.
        // Collectors.toSet: Raccoglie gli elementi dello Stream in un set.
        // Collectors.toMap: Raccoglie gli elementi dello Stream in una mappa, specificando le funzioni di mappatura per le chiavi e i valori.

        // Collectors.summinglnt, summingLong, summingDouble: Calcola la somma dei valori interi, dei valori long o dei valori double
        // all'interno dello Stream.
        // Collectors.averaginglnt, averagingLong, averagingDouble: Calcola la media dei valori interi, dei valori long o dei valori double
        // all'interno dello Stream.
        // Altri Collectors come joining(), partitioningBy(), reducing(), ecc., offrono funzionalità avanzate per l'aggregazione dei dati
        Faker faker = new Faker(Locale.ITALIAN);
        Supplier<List<User>> randomUser = () -> {
            List<User> users = new ArrayList<>();
            Random random = new Random();
            for (int i = 0; i < 100; i++) {
                users.add(new User(faker.leagueOfLegends().champion(), faker.gameOfThrones().character(), random.nextInt(0, 100), faker.hobbit().location()));
            }
            return users;
        };

        List<User> randomUsersList = randomUser.get();
        // Collectors.groupingBy: Raggruppa gli elementi dello Stream in una mappa basata su una funzione di raggruppamento.
        // Ritorna una Map
        // Quando si va a raggruppare con il groupingBy la chiave è il "filtro" con cui vanno a essere raggruppati gli utenti, il valore è la lista che si andrà a creare in base alla richiesta della lambda
        Map<String, List<User>> userByCity = randomUsersList.stream().filter(user -> user.getAge() < 18).collect(Collectors.groupingBy(User::getCity));
//        userByCity.forEach((city, users) -> System.out.println("City: " + city + ", users: " + users));

        Map<Integer, List<User>> groupingByAge = randomUsersList.stream().filter(user -> user.getAge() < 18).collect(Collectors.groupingBy(User::getAge));
//        groupingByAge.forEach((age, user) -> System.out.println("Età: " + age + " User: " + user));

        Map<String, List<User>> groupingBySurname = randomUsersList.stream().filter(user -> user.getAge() > 18).collect(Collectors.groupingBy(User::getSurname));
//        groupingBySurname.forEach((cognome, user) -> System.out.println("Surname: " + cognome + ", users: " + user));


        //--------------------JOINING--------------------
        //Concateniamo nomi e cognomi degli utenti in un unica stringa
        //Esempio con reducer
        String namesSurnames = randomUsersList.stream().map(user -> user.getName() + " " + user.getSurname()).reduce("", (partialString, stringToAdd) -> partialString + " " + stringToAdd + ",");
        //Esempio con joining, ha bisogno di Stringhe ed è molto più pratico e veloce
        String namesSurnamesJoin = randomUsersList.stream().map(user -> user.getName() + " " + user.getSurname()).collect(Collectors.joining("\n"));
//        System.out.println(namesSurnamesJoin);

        // Somma delle età degli utenti
        int sommaEta = randomUsersList.stream().collect(Collectors.summingInt(User::getAge));
//        System.out.println(sommaEta);

        // Calcolo dell'età media con Collectors.averagingInt
        double etaMedia = randomUsersList.stream().collect(Collectors.averagingInt(User::getAge));
//        System.out.println(etaMedia);

        Map<String, Double> averagePerCity = randomUsersList.stream().collect(Collectors.groupingBy(User::getCity, Collectors.averagingInt(User::getAge)));
//        averagePerCity.forEach((city, averagePerCountry) -> System.out.println("City: " + city + ", average age: " + averagePerCountry));

        // Raggruppiamo gli utenti per città e calcoliamo statistiche tipo età media, somma delle età, età massima, età minima
        Map<String, IntSummaryStatistics> statistica = randomUsersList.stream().collect(Collectors.groupingBy(User::getCity, Collectors.summarizingInt(User::getAge)));
//        statistica.forEach((cities, stats) -> System.out.println(cities + " " + stats));

        //--------------------------COMPARATORS----------------------
        //1. Ordiniamo la lista utente per età crescente.
        List<User> sortByAge = randomUsersList.stream().sorted(Comparator.comparing(User::getAge)).toList();
        List<User> sortByAgeAscending = randomUsersList.stream().sorted(Comparator.comparing(User::getAge).reversed()).toList();
//        sortByAgeAscending.forEach(System.out::println);

        List<User> sortedBySurname = randomUsersList.stream().sorted(Comparator.comparing(User::getSurname)).toList();
//        sortedBySurname.forEach(System.out::println);

        // Ordiniamo per età e raggruppiamo per città
        Map<String, List<User>> userAgeAndCity = randomUsersList.stream().sorted(Comparator.comparing(User::getAge)).collect(Collectors.groupingBy(User::getCity));
//        userAgeAndCity.forEach((city, user) -> System.out.println(city + " " + user));

        //-----------------------LIMIT-------------------
        //Serve per limitare la scelta da una lista
        List<User> limitOld = randomUsersList.stream().sorted(Comparator.comparing(User::getAge).reversed()).limit(10).toList();
        limitOld.forEach(System.out::println);

        //----------------SKIP-------------------------
        // Mi fa saltare un toto di posizioni nella lista
        List<User> limitOldSkip = randomUsersList.stream().sorted(Comparator.comparing(User::getAge).reversed()).skip(10).limit(10).toList();
        limitOldSkip.forEach(System.out::println);

        //MapToDouble, MapTolnt, MapToLong

        //------------------MAP TO-------------------------------

        //MEtodo reduce
        int total = randomUsersList.stream().map(User::getAge).reduce(0, Integer::sum);

        //Metodo collect
        int total2 = randomUsersList.stream().collect(Collectors.summingInt(User::getAge));

        //Questa è la versione del MapTo
        int total3 = randomUsersList.stream().mapToInt(User::getAge).sum();

        //Optional sono cose che vedremo più in la
        OptionalDouble average2 = randomUsersList.stream().mapToInt(User::getAge).average();
        if (average2.isPresent())
            System.out.println(average2.getAsDouble());
        else System.out.println("Niente media");

        //Eta massima
        OptionalInt totalMax = randomUsersList.stream().mapToInt(User::getAge).max();
        if (totalMax.isPresent()) System.out.println(totalMax);
        else System.out.println("Non c'è max? E dove è andato?");

        //Statistiche col MapToInt
        IntSummaryStatistics stats = randomUsersList.stream().mapToInt(User::getAge).summaryStatistics();
        System.out.println(stats);
    }
}
