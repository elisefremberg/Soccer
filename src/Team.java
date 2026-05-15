//Name: e.g. Elise Fremberg
//Computing ID: kae6ja@virginia.edu
//Homework Name: HW 3 - Soccer
//Resources used (if applicable): for sort(): https://www.geeksforgeeks.org/dsa/bubble-sort-algorithm/  for equal(): https://stackoverflow.com/questions/10154305/java-checking-equality-of-arrays-order-doesnt-matter?utm_source=chatgpt.com
public class Team {

    //only attribute is an array of Players
    private Player[] team;

    //constructor that takes an array of Player objects
    public Team(Player[] players){
        //making an array with the same length as the argument array
        team = new Player[players.length];

        //deep copy of argument
        for(int i = 0; i < players.length; i++){
            team[i] = new Player(players[i].getName(), players[i].getPosition(), players[i].getMinutes(), players[i].getGoals(), players[i].getAssists(), players[i].getSOG());
        }
    }

    //accessor method
    public Player[] getTeam(){
        //deep copy
        Player[] copy = new Player[team.length];
        for(int i = 0; i < team.length; i++){
            copy[i] = new Player(team[i].getName(), team[i].getPosition(), team[i].getMinutes(), team[i].getGoals(), team[i].getAssists(), team[i].getSOG());
        }
        return copy;
    }

    //mutator method
    //need another deep copy here
    public void setTeam(Player[] players){
        team = new Player[players.length];

        //deep copy
        for(int i = 0; i < players.length; i++){
            team[i] = new Player(players[i].getName(), players[i].getPosition(), players[i].getMinutes(), players[i].getGoals(), players[i].getAssists(), players[i].getSOG());
        }
    }

    //equals method to see if the two teams and the players on the team are equals
    @Override
    public boolean equals(Object o){
        //check if its null
        if (o == null){
            return false;
        }
        //check if it is an alias
        if (this == o){
            return true;
        }
        //if o is not an instance of Team, return false
        if (!(o instanceof Team)){
            return false;
        }
        else{
            //cast o to be a Team object
            Team t = (Team) o;

           //checking if its the same length because if its the same length and all the players match then they are equal
            if (team.length != t.getTeam().length){
                return false;
            }

            //go through each element through the array of players in team
            for (int i = 0; i < team.length; i++){
                //have a boolean variable to keep track if a Player is in both
                boolean playerMatch = false;
                //go through and search for each element in Team to t to see if they have an equal Player
                for (int j = 0; j < t.getTeam().length; j++){
                    if (team[i].equals(t.getTeam()[j])){
                        //if a matching player is found then set playerFound to true
                        playerMatch = true;
                        break;
                    }
                }
                //if no matching player is found then return false bc they are not equal
                if (!playerMatch){
                    return false;
                }
            }
            //if all elements match then return true
            return true;
        }
    }

    //toString method to print each player, their position, and associated statistics on a single line
    public String toString(){
        String result = "";
        //go through each player
        for(int i = 0; i < team.length; i++){
            result += team[i].getName() + " " + team[i].getPosition() + " " + team[i].getMinutes() + " " + team[i].getGoals() + " " + team[i].getAssists() + " " + team[i].getSOG();
        }
        return result;
    }

    //returns the overall shots on goal average of the team
    public double SOGAverage(){
        double sum = 0;
        //loops through team and adds together all SOGs of all the players
        for(int i = 0; i < team.length; i++){
            sum += team[i].getSOG();
        }
        //divide by total number of players to get the average
        return sum / team.length;
    }

    //counts the number of players on the team that are a certain position
    public int positionCount(String pos){
        int count = 0;
        //goes through each player in team and see if it matches the desired position, if so, increments count
        for(int i = 0; i < team.length; i++){
            if(team[i].getPosition().equalsIgnoreCase(pos)){
                count++;
            }
        }
        return count;
    }

    //method that returns an array of Player objects sorted in descending order by minutesPlayed
    //using a bubble sort
    public Player[] sort(){
        //check to see if a swap has happened
        boolean swapped = true;

        //make a new array of Players with same length so we can deep copy
        Player[] copy = new Player[team.length];

        //make the deep copy
        for(int k = 0; k < copy.length; k++){
            copy[k] = new Player(team[k].getName(), team[k].getPosition(), team[k].getMinutes(), team[k].getGoals(), team[k].getAssists(), team[k].getSOG());
        }

        //we are going to sort the deep copy we just made
        //goes through the array of Players in copy
        for(int i = 0; i < copy.length - 1; i++){
            //will use this temp variable later in the sort
            Player temp;
            //we are assuming that no swaps will happen
            swapped = false;
            //again going through each Player in array but this loop will be so we can compare to adjacent Players
            //(copy.length - i - 1) because with each pass through the array, i elements are already sorted
            for(int j = 0; j < copy.length - i - 1; j++){
                //compares the minutes played of every adjacent Player
                if(copy[j].getMinutes() < copy[j + 1].getMinutes()){
                    // if the current element is smaller than the next one, they are in the wrong order and swap team[i] and team[i+1]
                    temp = copy[j];
                    copy[j] = copy[j + 1];
                    copy[j + 1] = temp;
                    //keeps track that atleast one swap happend this pass through
                    swapped = true;
                }
            }

            //if no swaps happen in the entire pass that makes that it is already sorted correctly and we can just end the sort
            if (swapped == false){
                break;
            }
        }
        return copy;
    }

    //method to check to see if a certain person is on the team based on their name
    public boolean onTeam(String name){
        boolean onTeam = false;
        //goes through team and if one of the player's name is equal to the argument then onTeam true
        for(int i = 0; i < team.length; i++){
            if (team[i].getName().equalsIgnoreCase(name)){
                onTeam = true;
            }
        }
        return onTeam;
    }

    //returns the Player that scored the most goals on the team
    public Player mostGoals(){
        //variable to keep track of the highest number of goals
        int mostGoals = team[0].getGoals();
        //variable to keep track of the index of the player with the highest number of goals
        int index = 0;
        //goes through the team and keeps updating each time it finds a player with a higher number of goals
        for(int i = 1; i < team.length; i++){
            if(team[i].getGoals() > mostGoals){
                mostGoals = team[i].getGoals();
                index = i;
            }
        }
        return team[index];
    }
}
