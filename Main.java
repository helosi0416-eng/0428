public class Main {
    public static void main(String[] args) {
        // 將陣列大小改為 13，因為總共有 13 個講義頁面 (第2頁到第14頁)
        LecturePage[] pages = new LecturePage[13]; 

        // 依序把每一頁的資訊建立成物件，並放進陣列中
        // 陣列的索引 (index) 是從 0 開始的
        pages[0] = new LecturePage(2, "機率的定義", "P(A) = 事件A發生的個數 / 全部可能情況");
        pages[1] = new LecturePage(3, "樣本空間(Sample Space)", "S:所有可能結果的集合");
        pages[2] = new LecturePage(4, "事件(Event)", "A:我們關心的事件");
        
        // --- 新增的講義內容 ---
        pages[3] = new LecturePage(5, "基本公式", "P(A) = n(A) / n(S) (口訣:我要的/全部的)");
        pages[4] = new LecturePage(6, "補事件", "P(A^C) = 1 - P(A) (例如:不是建中的機率)");
        pages[5] = new LecturePage(7, "聯集(OR)", "P(A U B) = P(A) + P(B) - P(A ∩ B)，若互斥: P(A U B) = P(A) + P(B)");
        pages[6] = new LecturePage(8, "交集(AND)", "P(A ∩ B) = P(A)P(B|A) 也可寫成 P(B)P(A|B)");
        pages[7] = new LecturePage(9, "條件機率", "P(A|B) = P(A ∩ B) / P(B) (意思:已知B發生,A的機率)");
        pages[8] = new LecturePage(10, "獨立事件", "若A、B獨立: P(A ∩ B) = P(A)P(B) 且 P(A|B) = P(A)");
        pages[9] = new LecturePage(11, "貝氏定理", "P(A|B) = P(B|A)P(A) / P(B) (用途:已知結果,反推原因)");
        pages[10] = new LecturePage(12, "全機率公式", "P(A) = Σ P(A|Bi)P(Bi)");
        pages[11] = new LecturePage(13, "學校例子", "交大中:建中 J人,北一女B人,總人數N。 P(建中)=J/N, P(北一女)=B/N");
        pages[12] = new LecturePage(14, "建中或北一女", "P(建中 U 北一女) = (J+B)/N (因為兩者互斥)");

        // 使用 for 迴圈，把陣列裡每個物件的 display() 叫出來執行
        System.out.println("正在輸出 Assignment 1 - Probability 講義物件：\n");
        for (int i = 0; i < pages.length; i++) {
            pages[i].display();
        }
    }
}