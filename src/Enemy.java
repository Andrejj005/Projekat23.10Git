public class Enemy {
        public String ime;
        public int x;
        public int y;
        public int width;
        public int height;
        public int damage;

    public Enemy(String ime, int x, int y, int width, int height, int damage) {
        this.ime = ime;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.damage = damage;
    }

    public String getIme() {
            return ime;
        }
        public void setIme(String ime) {
            this.ime = ime;
        }

        public int getX() {
            return x;
        }

        public void setX(int x) {
            this.x = x;
        }

        public int getY() {
            return y;
        }

        public void setY(int y) {
            this.y = y;
        }

        public int getWidth() {
            return width;
        }

        public void setWidth(int width) {
            this.width = width;
        }

        public int getHeight() {
            return height;
        }

        public void setHeight(int height) {
            this.height = height;
        }

        public int getDamage() {
            return damage;
        }

        public void setDamage(int health) {
            if (health < 0) {
                this.damage = 0;
            } else this.damage = Math.min(health, 100);
        }
        public void toEnemy(){
            System.out.println("Enemy["+ime+"],"+x+","+y+") "+width+"x"+height+" HP="+damage+"");
        //Player[Player1] @ (10,5) 32x32 HP=85
         }

    }

