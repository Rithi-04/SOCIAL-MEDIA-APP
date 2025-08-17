import java.util.*;

// Post class
class Post {
    int postId;
    String content;
    List<String> comments;

    Post(String content, int id) {
        this.postId = id;
        this.content = content;
        this.comments = new ArrayList<>();
    }

    void addComment(String s) {
        comments.add(s);
    }
}

public class Main {
    static int globalId = 1;
    static List<Post> posts = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Upload Post
    static void uploadPost() {
        int pid = globalId++;
        System.out.println("Enter the content:");
        sc.nextLine(); // clear buffer
        String postContent = sc.nextLine();
        posts.add(new Post(postContent, pid));
        System.out.println("Post uploaded successfully!");
        System.out.println("Your post content is: " + posts.get(posts.size() - 1).content);
    }

    // View Posts
    static void viewPosts() {
        if (posts.isEmpty()) {
            System.out.println("No posts available!");
            return;
        }
        System.out.println("----- Display of Posts -----");
        for (Post p : posts) {
            System.out.println("Post ID: " + p.postId);
            System.out.println("Content: " + p.content);
            if (!p.comments.isEmpty()) {
                System.out.println("Comments: ");
                for (String c : p.comments) {
                    System.out.println(" - " + c);
                }
            }
            System.out.println("----------------------");
        }
        System.out.println("----- End of Posts -----");
    }

    // Delete Post
    static void deletePost() {
        System.out.println("Enter the post id to be deleted: ");
        int id = sc.nextInt();
        Iterator<Post> it = posts.iterator();
        while (it.hasNext()) {
            Post p = it.next();
            if (p.postId == id) {
                it.remove();
                System.out.println("Post deleted successfully!");
                return;
            }
        }
        System.out.println("Post not found!");
    }

    // Add Comment
    static void addComment() {
        System.out.println("Enter the post id to comment: ");
        int id = sc.nextInt();
        sc.nextLine(); // clear buffer
        System.out.println("Enter the comment: ");
        String cmt = sc.nextLine();
        for (Post p : posts) {
            if (p.postId == id) {
                p.addComment(cmt);
                System.out.println("Comment added successfully!");
                return;
            }
        }
        System.out.println("Post not found!");
    }

    // Main Method
    public static void main(String[] args) {
        System.out.println("Welcome to Social Media Feed Application");

        while (true) {
            System.out.println("\n1. Upload a Post");
            System.out.println("2. View all Posts");
            System.out.println("3. Delete a Post");
            System.out.println("4. Add a Comment");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    uploadPost();
                    break;
                case 2:
                    viewPosts();
                    break;
                case 3:
                    deletePost();
                    break;
                case 4:
                    addComment();
                    break;
                case 5:
                    System.out.println("Exiting... Goodbye!");
                    return;
                default:
                    System.out.println("Invalid Choice! Try Again.");
            }
        }
    }
}
