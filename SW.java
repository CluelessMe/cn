class SlidingWindow {
    int windowSize;
    int totalPackets;
    int currentPacket;

    SlidingWindow(int windowSize, int totalPackets) {
        this.windowSize = windowSize;
        this.totalPackets = totalPackets;
        this.currentPacket = 0; 
    }

   
    public void sendPackets() {
        while (currentPacket < totalPackets) {
            // Send packets within the window limit
            for (int i = 0; i < windowSize && currentPacket < totalPackets; i++) {
                System.out.println("Sending packet " + currentPacket);
                currentPacket++;
            }
            receiveAck();
        }
    }

    private void receiveAck() {
        System.out.println("Acknowledgment received for window up to packet " +
                (currentPacket - 1));
    }
}

public class SW {
    public static void main(String[] args) {
        int windowSize = 4; 
        int totalPackets = 10; 

        SlidingWindow slidingWindow = new SlidingWindow(windowSize, totalPackets);
        slidingWindow.sendPackets();
    }
}
