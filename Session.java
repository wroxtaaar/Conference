import java.util.ArrayList;
import java.util.List;

class Session {
    int startMinutes; // from 9:00AM = 0 min
    int maxMinutes;
    List<Talk> talks = new ArrayList<>();

    Session(int startMinutes, int maxMinutes) {
        this.startMinutes = startMinutes;
        this.maxMinutes = maxMinutes;
    }

    boolean addTalk(Talk talk, int currentMinutes) {
        if (currentMinutes + talk.duration <= maxMinutes) {
            talks.add(talk);
            return true;
        }
        return false;
    }
}