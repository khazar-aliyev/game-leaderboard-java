import java.util.ArrayList;
public class Game {
    private String gameName;
    private ArrayList<Player> players;
    public Game(String gameName) {
        setGameName(gameName);
        this.players = new ArrayList<Player>();
    }
    private void setGameName(String gameName) {
        if (gameName == null || gameName.isEmpty()) {
            this.gameName = "Default Championship";
        } else {
            this.gameName = gameName;
        }
    }
    public String getGameName() {
        return gameName;
    }
    public ArrayList<Player> getPlayers() {
        return players;
    }
    public int findPlayer(int id){
        for (int i=0;i<players.size();i++){
            if (players.get(i).getPlayerId()==id){
                return i;
            }
        }
        return -1;
    }
    public int searchPlayerByName(String name){
        for (int i =0;i<players.size();i++){
            if(players.get(i).getPlayerName().equalsIgnoreCase(name)){
                return i;
            }
        }
        return -1;
    }
    public boolean insertPlayer(int id, String name, int score){
        if(players.size()>49){
            return false;
        }
        if (name == null || name.isEmpty() || id < 0 || score < 0) {
        return false;
        }
        if(findPlayer(id)!=-1){
            return false;
        }
        int p=0;
        while(p<players.size()&&players.get(p).getScore()>=score){
            p++;
        }
        players.add(p, new Player(id,name,score));
        return true;
    }
    public int removeBelow(int threshold){
        int removed = 0;
        for (int i = players.size() - 1; i >= 0; i--) {
            if (players.get(i).getScore() < threshold) {
                players.remove(i);
                removed++;
            }
        }
        return removed;
    }
   public boolean updateScore(int id, int newScore) {
    if (newScore < 0) {
        return false;
    }
    for (int i = 0; i < players.size(); i++) {
        if (players.get(i).getPlayerId() == id) {
            Player p = players.remove(i);
            p.setScore(newScore);
            int position = 0;
            while (position < players.size() && players.get(position).getScore() >= newScore) {
                position++;
            }
            players.add(position, p);
            return true;
        }
    }
    return false;
    }
    public void displayPlayer(int id){
        int index = findPlayer(id);
        if (index == -1) {
            System.out.println("Player with ID " + id + " does not exist.");
        } else {
            Player p = players.get(index);
            System.out.println("ID: " + p.getPlayerId()+ ", Name: " + p.getPlayerName()+ ", Score: " + p.getScore());
        }
    }
    public void displayPlayersByName(String name) {
        int index = searchPlayerByName(name);
        if (index == -1) {
            System.out.println("No player found with the name " + name + ".");
        } else {
            Player p = players.get(index);
            System.out.println("ID: " + p.getPlayerId()+ ", Name: " + p.getPlayerName()+ ", Score: " + p.getScore());
        }
    }
    public void displayLeaderboard() {
        System.out.println("Leaderboard: " + gameName);

        if (players.isEmpty()) {
            System.out.println("No players in this game yet.");
            return;
        }

        System.out.printf("%-6s %-10s %-15s %-6s%n", "Rank", "Player ID", "Player Name", "Score");
        for (int i = 0; i < players.size(); i++) {
            Player p = players.get(i);
            System.out.printf("%-6d %-10d %-15s %-6d%n",
                    i + 1, p.getPlayerId(), p.getPlayerName(), p.getScore());
        }
    }

}