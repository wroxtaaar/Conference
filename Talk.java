class Talk {
    String title;
    int duration; // in minutes

    Talk(String title, int duration) {
        this.title = title;
        this.duration = duration;
    }

    @Override
    public String toString() {
        return title + " " + (duration == 5 ? "lightning" : duration + "min");
    }
}