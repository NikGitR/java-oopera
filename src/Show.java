import java.util.ArrayList;

class Show {

    protected String title;
    protected int duration;
    protected Director director;
    protected ArrayList<Actor> listOfActors;

    public Show(String title, int duration, Director director) {
        this.title = title;
        this.duration = duration;
        this.director = director;
        this.listOfActors = new ArrayList<>();
    }


    public void printDirector() {
        System.out.println("Режиссер: " + director);
    }


    public void printActors() {
        System.out.println("Актеры спектакля \"" + title + "\":");
        for (Actor actor : listOfActors) {
            System.out.println(actor);
        }
    }


    public void addActor(Actor actor) {
        if (listOfActors.contains(actor)) {
            System.out.println("Такой актер уже есть в спектакле!");
            return;
        }
        listOfActors.add(actor);
    }


    public void replaceActor(Actor newActor, String oldSurname) {
        if (listOfActors.contains(newActor)) {
            System.out.println("Актер "
                    + newActor.getSurname()
                    + " уже участвует в спектакле.");
            return;
        }

        for (int i = 0; i < listOfActors.size(); i++) {
            Actor currentActor = listOfActors.get(i);
            if (currentActor.getSurname().equals(oldSurname)) {
                listOfActors.set(i, newActor);
                System.out.println("Актер " + oldSurname + " заменен на " + newActor.getName());
                return;
            }
        }
        System.out.println("Актер с фамилией "
                + oldSurname + " не найден.");
    }
}
