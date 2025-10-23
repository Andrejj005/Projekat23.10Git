import java.util.Scanner;
import java.util.ArrayList;
public class Game {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Player player = new Player(10, 5, 32, 32, 85);
        System.out.print("Player name: ");
        String name = sc.nextLine().trim().replaceAll("\\s+", " ");
        while (name.isEmpty()) {
            System.out.print("Player name cannot be empty. Player name: ");
            name = sc.nextLine().trim().replaceAll("\\s+", " ");
        }
        name = name.substring(0, 1).toUpperCase() + name.substring(1);
        player.setIme(name);
        System.out.print("Player health: ");
        player.setHealth(sc.nextInt());
        System.out.print("Player Height: ");
        player.setHeight(sc.nextInt());
        System.out.print("Player Width: ");
        player.setWidth(sc.nextInt());
        System.out.print("Player position(x): ");
        player.setX(sc.nextInt());
        System.out.print("Player position(y): ");
        player.setY(sc.nextInt());
        sc.nextLine();

        player.toPlayer();

        //------------Enemy-------------//
        Enemy enemy = new Enemy("Zeljko", 100, 50, 32, 32, 100);
        Enemy enemy1 = new Enemy("Djordje", 100, 50, 32, 32, 100);


        ArrayList<Enemy> enemies = new ArrayList<Enemy>();

        System.out.print("Enter enemy data (format: Name;x,y;widthxheight;damage): ");
        String data = sc.nextLine();

        // Validate input format
        if (data.trim().isEmpty()) {
            System.out.println("Error: Empty input provided");
            return;
        }

        String[] parts = data.split(";");
        if (parts.length < 4) {
            System.out.println("Error: Invalid format. Expected format: Name;x,y;widthxheight;damage");
            return;
        }

        String[] coords = parts[1].split(",");
        if (coords.length < 2) {
            System.out.println("Error: Invalid coordinates format. Expected format: x,y");
            return;
        }

        String[] size = parts[2].split("x");
        if (size.length < 2) {
            System.out.println("Error: Invalid size format. Expected format: widthxheight");
            return;
        }

        try {
            String enemyName = parts[0].trim();
            int enemyX = Integer.parseInt(coords[0].trim());
            int enemyY = Integer.parseInt(coords[1].trim());
            int enemyWidth = Integer.parseInt(size[0].trim());
            int enemyHeight = Integer.parseInt(size[1].trim());
            int enemyDamage = Integer.parseInt(parts[3].trim());
            enemy1.setHeight(enemyHeight);
            enemy1.setIme(enemyName);
            enemy1.setX(enemyX);
            enemy1.setY(enemyY);
            enemy1.setWidth(enemyWidth);
            enemy1.setDamage(enemyDamage);
            // Display the enemy
            enemies.get(0).toEnemy();
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid number format in input");
        }


        //-----check collision-----//
        int playerX = player.getX()+player.getWidth();
        int playerY = player.getY()+ player.getHeight();
        int enemyx = enemy.getX()+ enemy.getWidth();
        int enemyy = enemy.getY()+ enemy.getWidth();


    }
}
