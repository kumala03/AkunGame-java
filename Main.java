class AkunGame {
    private String username;
    protected int level = 1;

    // Constructor
    public AkunGame(String username) {
        if (username == null || username.isEmpty()) {
            this.username = "Player";
        } else {
            this.username = username;
        }
    }

    public String getUsername() {
        return username;
    }

    public int getLevel() {
        return level;
    }

    public void setUsername(String username) {
        if (username == null || username.isEmpty()) {
            return;
        }
        this.username = username;
    }

    public boolean naikLevel() {
        if (level < 100) {
            level++;
            return true;
        }
        return false;
    }
}

class AkunWarrior extends AkunGame {
    public AkunWarrior(String username) {
        super(username);
    }
}

public class Main {
    public static void main(String[] args) {

        AkunWarrior w = new AkunWarrior("MimiWarrior");

        w.setUsername("");
        System.out.println(w.getUsername());

        w.setUsername("MimiTheBrave");
        System.out.println(w.getUsername());

        while (w.naikLevel()) {
        }
        System.out.println(w.getLevel());

        boolean hasil = w.naikLevel();
        System.out.println(hasil);

        // w.username = "X"; 
        // ERROR jika diaktifkan karena username private
    }
}
