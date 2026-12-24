public class Player{
    private  int playerId;
    private String playerName;
    private  int score;
    public Player(int playerId, String playerName, int score) {
    setPlayerId(playerId);
    setPlayerName(playerName);
    setScore(score);
    }
    public int getPlayerId(){
        return playerId;
    }
    public String getPlayerName(){
        return playerName;
    }
    public int getScore(){
        return score;
    }
    public void setPlayerId(int playerId){
        if (playerId<=0){
            this.playerId=1;
        }else{
            this.playerId=playerId;
        }
    }
    public void setPlayerName(String playerName){
        if(playerName==null||playerName.equals("")){
            this.playerName="Unknown";
        }else{
            this.playerName=playerName;
        }
    }
    public void setScore(int score){
        if(score<0){
            this.score=0;
        }else{
            this.score=score;
        }
    }
    @Override
    public boolean equals(Object obj){
        if (this==obj){
            return true;
        }
        if (obj == null || !(obj instanceof Player)) {
            return false;
        }
        Player other = (Player) obj;
        return this.playerId == other.playerId;
    }
    @Override
    public String toString() {
        return playerId + ": " + playerName + " " + score;
    }
}