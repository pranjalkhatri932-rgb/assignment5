
public class StorageBay {
    CargoPod[] pods;

    public StorageBay() {
        pods = new CargoPod[5];

        for (int i = 0; i < pods.length; i++) {
            String contents = "Empty";

            if (i == 2) {
                contents = "Power Cell";
            } else if (i == 4) {
                contents = "Hazard";
            }

            pods[i] = new CargoPod(i, contents);
        }
    }
}
