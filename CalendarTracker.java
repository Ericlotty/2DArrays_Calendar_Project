package Array2D_Calendar_Project;
// 2D array to represent a calendar with 5 weeks and 7 days per week
public class CalendarTracker {
    String[][] calendar = {
        {"volunteer", "delivery", null, null, "doctor", null, "soccer"},
        {null, "exam 1", null, "mechanic", null, null, "soccer"},
        {"volunteer", "off work", null, "birthday", null, "concert", null},
        {null, "exam 2", null, null, "doctor", null, "soccer"},
        {"visit family", null, null, null, null, null, null}
    };
    // Method to print all events for each week and count the number of events per week
    public void printWeeklyEvents() {
        int numberOfEventsPerWeek;
        for(int i = 0; i < calendar.length; i++) {
            numberOfEventsPerWeek = 0;
            for(int j = 0; j < calendar[i].length; j++) {
                String event = calendar[i][j];
                if(event != null && !event.equals("")) {
                    System.out.println("Week: " + (i + 1) + ", Day: " + (j + 1) + ", Event: " + event);
                    numberOfEventsPerWeek++;
                }
            }
            System.out.println("Total number of events for week " + (i+1) + ": " + numberOfEventsPerWeek + "\n");
        }
    }
    // Method to print the total number of events for each weekday across all weeks
    public void printEventsByWeekday() {
        int numberOfEventsPerWeekday;
        String[] days = {"Sundays", "Mondays", "Tuesdays", "Wednesdays", "Thursdays", "Fridays", "Saturdays"};
        for(int i = 0; i < calendar[0].length; i++) {
            numberOfEventsPerWeekday = 0;
            for(int j = 0; j < calendar.length; j++) {
                String event = calendar[j][i];
                if(event != null && !event.equals("")) {
                    numberOfEventsPerWeekday++;
                }
            }
            System.out.println("Number of events on " + days[i] + ": " + numberOfEventsPerWeekday);
        }
    }
}