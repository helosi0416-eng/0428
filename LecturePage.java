public class LecturePage {
    // 定義屬性
    int pageNumber;
    String title;
    String content;

    // 建構子 (Constructor)：用來初始化物件
    public LecturePage(int pageNumber, String title, String content) {
        this.pageNumber = pageNumber;
        this.title = title;
        this.content = content;
    }

    // 顯示該頁資訊的方法
    public void display() {
        System.out.println("===============================");
        System.out.println("Page: " + pageNumber);
        System.out.println("Title: " + title);
        System.out.println("Content: " + content);
        System.out.println("===============================\n");
    }
}