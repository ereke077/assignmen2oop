public class AppointmentDetails {
    private String date;
    private String time;
    private String room;

    public AppointmentDetails(String date, String time, String room) {
        this.date = valid(date, "TBD");
        this.time = valid(time, "TBD");
        this.room = valid(room, "TBD");
    }

    private String valid(String value, String fallback) {
        return (value != null && !value.isBlank()) ? value.trim() : fallback;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getRoom() {
        return room;
    }

    @Override
    public String toString() {
        return date + " at " + time + ", Room " + room;
    }
}