import java.util.*;
import java.util.regex.*;

public class ConferenceScheduler {

    static List<Talk> parseInput(String[] input) {
        List<Talk> talks = new ArrayList<>();
        Pattern pattern = Pattern.compile("(.*) (\\d+min|lightning)$");
        for (String line : input) {
            Matcher m = pattern.matcher(line.trim());
            if (m.matches()) {
                String title = m.group(1).trim();
                String time = m.group(2);
                int duration = time.equals("lightning") ? 5 : Integer.parseInt(time.replace("min", ""));
                talks.add(new Talk(title, duration));
            }
        }
        return talks;
    }

    static void schedule(List<Talk> talks) {
        int trackNo = 1;
        while (!talks.isEmpty()) {
            System.out.println("Track " + trackNo + ":");

            // Morning: 9AM – 12PM = 180 mins
            int time = 9 * 60; 
            int used = 0;
            Iterator<Talk> it = talks.iterator();
            while (it.hasNext() && used < 180) {
                Talk t = it.next();
                if (used + t.duration <= 180) {
                    printTime(time, t);
                    time += t.duration;
                    used += t.duration;
                    it.remove();
                }
            }
            System.out.println("12:00PM Lunch");

            // Afternoon: 1PM – 4PM/5PM
            time = 13 * 60; 
            used = 0;
            it = talks.iterator();
            while (it.hasNext() && used < 240) {
                Talk t = it.next();
                if (used + t.duration <= 240) {
                    printTime(time, t);
                    time += t.duration;
                    used += t.duration;
                    it.remove();
                }
                if (used >= 180 && !it.hasNext()) break; // allow 4PM networking
            }

            // Networking event
            if (time < 16 * 60) time = 16 * 60;
            System.out.println(formatTime(time) + " Networking Event\n");

            trackNo++;
        }
    }

    static void printTime(int minutes, Talk t) {
        System.out.println(formatTime(minutes) + " " + t);
    }

    static String formatTime(int minutes) {
        int h = minutes / 60;
        int m = minutes % 60;
        String ampm = h >= 12 ? "PM" : "AM";
        if (h > 12) h -= 12;
        return String.format("%02d:%02d%s", h, m, ampm);
    }

    public static void main(String[] args) {
        String[] input = {
            "Writing Fast Tests Against Enterprise Rails - 60min",
            "Overdoing it in Python - 45min",
            "Lua for the Masses - 30min",
            "Ruby Errors from Mismatched Gem Versions - 45min",
            "Common Ruby Errors - 45min",
            "Rails for Python Developers lightning",
            "Communicating Over Distance 60min",
            "Accounting-Driven Development - 45min",
            "Woah - 30min",
            "Sit Down and Write - 30min",
            "Pair Programming vs Noise - 45min",
            "Rails Magic - 60min",
            "Ruby on Rails: Why We Should Move On - 60min",
            "Clojure Ate Scala (on my project) - 45min",
            "Programming in the Boondocks of Seattle - 30min",
            "Ruby vs. Clojure for Back-End Development - 30min",
            "Ruby on Rails Legacy App Maintenance - 60min",
            "A World Without HackerNews - 30min",
            "User Interface CSS in Rails Apps - 30min"
        };

        List<Talk> talks = parseInput(input);
        schedule(talks);
    }
}
