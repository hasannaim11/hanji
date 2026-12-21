

public class jio {
    void network(){
        System.out.println("this is jio");
    }
}

class airtel{
    void network(){
        System.out.println("this is airtel");
    }
}

class mobile{
    airtel network;

    public mobile(airtel network) {
        this.network = network;
    }
    
    void call(){
        network.network();
    }
}