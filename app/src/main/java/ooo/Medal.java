package ooo;

class Medal<Head, Body, Leg>{
    private Head head;
    private Body body;
    private Leg leg;

    public Medal(Head head, Body body, Leg leg) {
        this.head = head;
        this.body = body;
        this.leg = leg;
    }

    public Head getHead() {
        return head;
    }

    public Body getBody() {
        return body;
    }

    public Leg getLeg() {
        return leg;
    }
}