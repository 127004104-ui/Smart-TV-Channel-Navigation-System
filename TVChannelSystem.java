import java.io.*;
import java.util.*;

/*
 * Smart TV Channel Navigation System
 * Console-Based Java Application
 */

public class TVChannelSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ChannelService service = new ChannelService();

        try {
            System.out.println("Select Language:");
            System.out.println("TA - Tamil");
            System.out.println("TE - Telugu");
            System.out.println("HI - Hindi");
            System.out.print("Enter language code: ");
            String language = sc.next().toUpperCase();

            System.out.println("\nSelect Category:");
            System.out.println("M - Music");
            System.out.println("V - Movies");
            System.out.println("C - Comedy");
            System.out.println("N - News");
            System.out.print("Enter category code: ");
            String category = sc.next().toUpperCase();

            List<String> channels = service.getChannels(language, category);

            System.out.println("\nAvailable Channels:");
            for (String ch : channels) {
                System.out.println("- " + ch);
            }

        } catch (InvalidChoiceException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}

/*
 * Handles channel data using file handling and collections
 */
class ChannelService {

    private Map<String, Map<String, List<String>>> data = new HashMap<>();

    public ChannelService() {
        loadChannelData();
    }

    private void loadChannelData() {

        try (BufferedReader br = new BufferedReader(new FileReader("channels.txt"))) {

            String line;
            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) continue;

                String[] parts = line.split(",");
                String language = parts[0];
                String category = parts[1];

                data.putIfAbsent(language, new HashMap<>());
                data.get(language).putIfAbsent(category, new ArrayList<>());

                for (int i = 2; i < parts.length; i++) {
                    data.get(language).get(category).add(parts[i]);
                }
            }

        } catch (IOException e) {
            System.out.println("Channel data file not found.");
        }
    }

    public List<String> getChannels(String language, String category)
            throws InvalidChoiceException {

        if (!data.containsKey(language)) {
            throw new InvalidChoiceException("Language not supported");
        }

        if (!data.get(language).containsKey(category)) {
            throw new InvalidChoiceException("Category not available");
        }

        return data.get(language).get(category);
    }
}

/*
 * Custom Exception class
 */
class InvalidChoiceException extends Exception {
    public InvalidChoiceException(String message) {
        super(message);
    }
}
 
