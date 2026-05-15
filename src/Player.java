//Name: e.g. Elise Fremberg
//Computing ID: kae6ja@virginia.edu
//Homework Name: HW 3 - Soccer
//Resources used (if applicable): None

public class Player {
    //declare the attributes
    private String name;
    private String position;
    private int minutesPlayed;
    private int goals;
    private int assists;
    private double sog;

    //no argument constrcutor
    public Player(){
        name = "Unknown";
        position = "defense";
        minutesPlayed = 0;
        goals = 0;
        assists = 0;
        sog = 0.0;

    }

    //constructer with arguments
    public Player(String n, String p, int mp, int g, int a, double sogp){
        //make sure name is never null or empty
        if (n != null && !n.isEmpty()){
            name = n;
        }
        //set a default name so name is never null
        else{
            name = "Unknown";
        }
        //validating that the positions that can be entered
        if (p.equalsIgnoreCase("defense") || p.equalsIgnoreCase("midfield") || p.equalsIgnoreCase("forward") || p.equalsIgnoreCase("goalie")){
            position = p;
        }
        //again, just giving it a default value so its neve null
        else{
            position = "defense";
        }
       //validating that input is a positive number
        if (mp >= 0){
            minutesPlayed = mp;
        }
        //validating that input is a positive number
        if (g >= 0){
            goals = g;
        }
        //validating that input is a positive number
        if (a >= 0){
            assists = a;
        }
        //make sure that shotsOnGoalPercentage is between 0 and 1
        if (sogp <= 1 && sogp >= 0){
            sog = sogp;
        }
    }

    //setters
    //setting name while validating that the argument is not null or empty
    public void setName (String n){
        if (n != null && !n.isEmpty()){
            name = n;
        }
    }

    //setting position while validating that the argument is one of the four established positions
    public void setPosition (String p){
        if (p.equalsIgnoreCase("defense") || p.equalsIgnoreCase("midfield") || p.equalsIgnoreCase("forward") || p.equalsIgnoreCase("goalie")){
            position = p;
        }
    }

    //setting minutesPlayed while makings sure the argument is positive
    public void setMinutesPlayed(int mp) {
        if (mp >= 0){
            minutesPlayed = mp;
        }
    }

    //setting goals while makings sure the argument is positive
    public void setGoals(int g) {
        if (g >= 0){
            goals = g;
        }
    }

    //setting assists while makings sure the argument is positive
    public void setAssists(int a) {
        if (a >= 0){
            assists = a;
        }
    }

    //setting SOG while makings sure the argument is between 0 and 1
    public void setSOG(double s) {
        if (s >= 0 && s <= 1){
            sog = s;
        }
    }

    //getters
    //returns name
    public String getName() {
        return name;
    }
    //returns position
    public String getPosition() {
        return position;
    }
    //return minutesPlayed
    public int getMinutes() {
        return minutesPlayed;
    }
    //returns goals
    public int getGoals() {
        return goals;
    }
    //return assists
    public int getAssists() {
        return assists;
    }
    //returns sog
    public double getSOG() {
        return sog;
    }

    //toString method so it actually prints out the information about a player (and not the memory address) on a single line
    @Override
    public String toString(){
        String result = "";
        result += "name: " + name + ", position: " + position + ", minutes played: " + minutesPlayed + ", goals: " + goals + ", assists: " + assists + ", shots on goal percentage: " + sog;
        return result;
    }

    //equals method to see if two players have the same position, minutes played, and sog
    public boolean equals(Object o){
        //if o is null, return false
        if (o == null){
            return false;
        }
        //if o is an alias of this, return true
        if (o == this){
            return true;
        }
        //if o is not a Player object, return false
        if (!(o instanceof Player)){
            return false;
        }
        else{
            //type cast o to a Player object
            Player p = (Player)o;
            //compare the data to see if all relevant data is equal
            if (name.equals(p.name) && position.equalsIgnoreCase(p.position) && minutesPlayed == p.minutesPlayed && Math.abs(sog - p.sog) < 0.0001){
                return true;
            }
        }
    return false;
    }
}
