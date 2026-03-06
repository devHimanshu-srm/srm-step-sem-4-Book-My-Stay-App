package UC2;

class SingleRoom extends Room {

    public SingleRoom() {
        super(1, 200, 1000);
    }

    public String getRoomType() {
        return "Single Room";
    }
}