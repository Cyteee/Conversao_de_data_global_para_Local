
void main() {
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    LocalDate d04 = LocalDate.parse("2010-01-15");
    LocalDateTime d05 = LocalDateTime.parse("2010-01-15T10:00:10");
    Instant d06 = Instant.parse("2010-01-15T10:00:10Z");

    LocalDate r1 = LocalDate.ofInstant(d06, ZoneId.systemDefault());
    LocalDate r2 = LocalDate.ofInstant(d06, ZoneId.of("Portugal"));
    LocalDateTime r3 = LocalDateTime.ofInstant(d06, ZoneId.systemDefault());
    LocalDateTime r4 = LocalDateTime.ofInstant(d06, ZoneId.of("Portugal"));

    System.out.println(r1);
    System.out.println(r2);
    System.out.println(r3);
    System.out.println(r4);

    System.out.println();
    System.out.println("d04 Dia do mes: " + d04.getDayOfMonth());
    System.out.println("d04 Mes do ano: " + d04.getMonthValue());
    System.out.println("d04 Ano da data: " + d04.getYear());

    System.out.println();
    System.out.println("d05 hora: " + d05.getHour());
    System.out.println("d05 minuto: " + d05.getMinute());

    sc.close();
}
