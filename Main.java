public class Main {
    public static void main(String[] args) {

        Player p1 = new Player("Ali", 20, "Forward");
        Player p2 = new Player("Fatima", 21, "Goalkeeper");
        Player p3 = new Player("Mohamed", 19, "Defender");


        Team team1 = new Team("Golden Stars", "Coach Ahmed");


        System.out.println("Team Name: " + team1.teamName);
        System.out.println("Coach: " + team1.coach);
        System.out.println("\nPlayers in the Team:");


        System.out.println(p1.name + " - " + p1.position + " - " + p1.age + " years");
        System.out.println(p2.name + " - " + p2.position + " - " + p2.age + " years");
        System.out.println(p3.name + " - " + p3.position + " - " + p3.age + " years");


        System.out.println("\nIndependent Player:");
        System.out.println(p1.name + " - " + p1.position + " - " + p1.age + " years");
    }
}
