// import statements to bring code from other libraries we need
import javax.imageio.ImageIO; // package used for reading and writing image files
import javax.swing.*; // package used to create GUI components
import java.awt.*; // package that give us access to colors, layout managers and image types
import java.io.IOException; // package that deals with input/output issues
import java.io.InputStream; // package that represents a stream of bytes
import java.net.URI; // package used for working with web addresses
import java.net.http.HttpClient;  // package  that lets us make http requests
import java.net.http.HttpRequest; // represents an HTTP request
import java.net.http.HttpResponse; // represents an HTTP response

void main() { // main method
    // getRandomAvatarStream() is a method call that returns an inputstream object
    // returned inputstream is stored in a variable / type InputStream - this is a reference type
    try {
        var avatarStream = getRandomAvatarStream();
        showAvatar(avatarStream); // this calls showAvatar method and passes avatarStream into it / avatarStream is a reference type
    } catch (IOException | InterruptedException e) {
        // if something goes wrong this will print the error
        // e.printStackTrace() is a method call - instance method of excep class
        e.printStackTrace(); // prints where the error happened
    }

}

InputStream getRandomAvatarStream() throws IOException, InterruptedException {
// it creates an array of strings / type: string
    // Pick a random style
    String[] styles = { "adventurer", "adventurer-neutral", "avataaars", "big-ears", "big-ears-neutral", "big-smile", "bottts", "croodles", "croodles-neutral", "fun-emoji", "icons", "identicon", "initials", "lorelei", "micah", "miniavs", "open-peeps", "personas", "pixel-art", "pixel-art-neutral" };
       var style = styles[(int)(Math.random() * styles.length)]; // picks a random index from the array
    // math.random() is a class method from java.lang.Math that returns between 0 and 1
    // styles.lenght = variable that returns the number of items in the array
    // style is a string - ref type

    // Generate a random seed
    var seed = (int)(Math.random() * 10000); // creates a random number between 0 and 9999 / seed is an integer - primitive type

    // Create an HTTP request for a random avatar
    // formats a URL string using the style and seed
    // URI.create is a static class that creates URI object from a string
    // URI is a class from java.net
    var uri = URI.create("https://api.dicebear.com/9.x/%s/png?seed=%d".formatted(style, seed));

    // create an http request using the uri
    var request = HttpRequest.newBuilder(uri).build(); // is a static class - returns a builder object / .build() instance that creates httprequest object / request is an httprequest for the reference type

    // Send the request
    // creates a new http client
    try (var client = HttpClient.newHttpClient()) {
        // httpresponse.bodyhandlers.ofinputstream() is a static method that gives instructions to return the body as inpustream
        // response is an httpresponse object
        var response = client.send(request, HttpResponse.BodyHandlers.ofInputStream());
        return response.body(); // ,body() is an instance that returns the body of the response as an inputstream
    }
}
// it takes an inputstream (ref type) and displays the image
void showAvatar(InputStream imageStream) {
    // create a new windows
    // jframe is a class from javax.swing
    // frame is a JFrame ref type
    JFrame frame = new JFrame("PNG Viewer");
    // setdefaultcloseoperation is a method that tells the window to close when X is clicked
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    // setresizable is a method when false means the user cant resize the window
    frame.setResizable(false);
    // setsize sets the width and height of the window
    frame.setSize(200, 200);
    // getcontentpane() returns a container
    // .setbackground(color.black) sets the background color
    // color.black is a variable from java.awt.color (class for color values)
    frame.getContentPane().setBackground(Color.BLACK);

    try {
        // Load the PNG image
        // imageio.read reads an inputstream and returns an image object
        // Image is a class from java.awt that represents images
        // image is an Image ref type
        Image image = ImageIO.read(imageStream);

        // Create a JLabel to display the image
        // create a new imageicon using the image constructor
        // JLabel and ImageIcon are from javax.swing
        JLabel imageLabel = new JLabel(new ImageIcon(image));
        // frame.add() adds the label to the window
        // border.layout.center tells it to center the image
        frame.add(imageLabel, BorderLayout.CENTER);

    } catch (IOException e) {
    // if reading the image fails, print the error
        e.printStackTrace();
    }
// make the window appear - setVisible is an instance method
    frame.setVisible(true);
}
