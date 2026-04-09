
/**
 * Read web server data and analyse hourly access patterns.
 * 
 * @author David J. Barnes and Michael Kölling.
 * @version 7.0
 */
public class LogAnalyzer
{
    public static final int HOURS_PER_DAY = 24;
    // Where to calculate the hourly access counts.
    private int[] hourCounts;
    // Use a LogfileReader to access the data.
    private LogfileReader reader;

    /**
     * Create an object to analyze hourly web accesses.
     */
    public LogAnalyzer()
    { 
        // Create the array object to hold the hourly
        // access counts.
        hourCounts = new int[HOURS_PER_DAY];
        // Create the reader to obtain the data.
        reader = new LogfileReader();
    }

    /**
     * Analyze the hourly access data from the log file.
     */
    public void analyzeHourlyData()
    {
        while(reader.hasNext()) {
            LogEntry entry = reader.next();
            int hour = entry.getHour();
            hourCounts[hour]++;
        }
    }

    /**
     * Print the hourly counts.
     * These should have been set with a prior
     * call to analyzeHourlyData.
     */
    public void printHourlyCounts()
    {
         int hour = 0;
    while(hour < hourCounts.length) {
        System.out.println(hour + ": " + hourCounts[hour]);
        hour++;
        }
    }
    
    /**
     * Print the lines of data read by the LogfileReader
     */
    public void printData()
    {
        reader.printData();
    }
    
    public int numberOfAccesses() 
    {
    int total = 0;

    for(int i = 0; i < hourCounts.length; i++) {
        total += hourCounts[i];
    }

    return total;
    }
    
    public int busiestHour() 
    {
    int max = hourCounts[0];
    int hourIndex = 0;

    for(int i = 1; i < hourCounts.length; i++) {
        if(hourCounts[i] > max) {
            max = hourCounts[i];
            hourIndex = i;
        }
    }

    return hourIndex;
    }
    
    public int quietestHour() {
    int min = hourCounts[0];
    int hourIndex = 0;

    for(int i = 1; i < hourCounts.length; i++) {
        if(hourCounts[i] < min) {
            min = hourCounts[i];
            hourIndex = i;
        }
    }

    return hourIndex;
    }
    
    public int busiestTwoHourPeriod() {
    int maxSum = 0;
    int hourIndex = 0;

    for(int i = 0; i < hourCounts.length - 1; i++) {
        int sum = hourCounts[i] + hourCounts[i + 1];

        if(sum > maxSum) {
            maxSum = sum;
            hourIndex = i;
        }
    }

    return hourIndex;
    }
}
