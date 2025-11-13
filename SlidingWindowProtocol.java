public class SlidingWindowProtocol {
    private int windowSize;
    private int[] frames;
    private boolean[] ack;
    private int frameCount;

    public SlidingWindowProtocol(int windowSize, int frameCount) {
        this.windowSize = windowSize;
        this.frameCount = frameCount;
        this.frames = new int[frameCount];
        this.ack = new boolean[frameCount];
        for (int i = 0; i < frameCount; i++) {
            frames[i] = i;
            ack[i] = false;
        }
    }

    public void sendFrames() {
        if (windowSize > frameCount / 2) {
            System.out.println("Error: Window size must be less than or equal to half of the frame count.");
            return;
        }

        int sendIndex = 0;

        while (sendIndex < frames.length) {
            for (int i = 0; i < windowSize && (sendIndex + i) < frames.length; i++) {
                System.out.println("Sending frame: " + frames[sendIndex + i]);
            }
            for (int i = 0; i < windowSize && (sendIndex + i) < frames.length; i++) {
                ack[sendIndex + i] = receiveAck(sendIndex + i);
            }
            while (sendIndex < frames.length && ack[sendIndex]) {
                sendIndex++;
            }
        }
    }

    public boolean receiveAck(int frame) {
        System.out.println("Receiving ack for frame: " + frame);
        return true;
    }

    public static void main(String[] args) {
        int windowSize = 3; 
        int frameCount = 6;

        SlidingWindowProtocol swp = new SlidingWindowProtocol(windowSize, frameCount);
        swp.sendFrames();
    }
}
