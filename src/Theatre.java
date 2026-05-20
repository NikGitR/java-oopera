public class Theatre {

    public static void main(String[] args) {
        System.out.println("Поехали!");


        // актеры
        Actor actor1 = new Actor(
                "Иван",
                "Петров",
                Gender.MALE,
                180
        );
            System.out.println();
        Actor actor2 = new Actor(
                "Анна",
                "Сидорова",
                Gender.FEMALE,
                170
        );

        Actor actor3 = new Actor(
                "Олег",
                "Иванов",
                Gender.MALE,
                185
        );

        // режиссеры
        Director director1 = new Director(
                "Алексей",
                "Смирнов",
                Gender.MALE,
                12
        );

        Director director2 = new Director(
                "Мария",
                "Кузнецова",
                Gender.FEMALE,
                8
        );

        // обычный спектакль
        Show drama = new Show(
                "Гамлет",
                120,
                director1
        );

        // опера
        Opera opera = new Opera(
                "Кармен",
                150,
                director2,
                "Жорж Бизе",
                "Либретто оперы Кармен",
                40
        );

        // балет
        Ballet ballet = new Ballet(
                "Щелкунчик",
                110,
                director1,
                "Чайковский",
                "Либретто балета Щелкунчик",
                "Мариус Петипа"
        );

        // добавление актеров
        drama.addActor(actor1);
        drama.addActor(actor2);

        opera.addActor(actor2);
        opera.addActor(actor3);

        ballet.addActor(actor1);
        ballet.addActor(actor3);

        // вывод актеров
        drama.printActors();
        System.out.println();

        opera.printActors();
        System.out.println();

        ballet.printActors();
        System.out.println();

        // замена актера
        drama.replaceActor(actor3, "Петров");

        System.out.println();
        drama.printActors();

        // попытка заменить отсутствующего актера
        System.out.println();
        opera.replaceActor(actor1, "Смирнов");

        // вывод либретто
        System.out.println();
        System.out.println("Либретто оперы:");
        opera.printLibretto();

        System.out.println();
        System.out.println("Либретто балета:");
        ballet.printLibretto();
    }
}

