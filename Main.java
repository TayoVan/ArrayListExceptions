import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MyArrayList list = new MyArrayList();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1 - add");
            System.out.println("2 - add first");
            System.out.println("3 - add by index");
            System.out.println("4 - get");
            System.out.println("5 - remove");
            System.out.println("6 - print");
            System.out.println("7 - clear");
            System.out.println("8 - size");
            System.out.println("9 - capacity");
            System.out.println("0 - exit");
            int choice = sc.nextInt();
            sc.nextLine();
            if (choice == 0) break;
            switch (choice) {
                case 1:
                    System.out.print("Enter value: ");
                    list.add(sc.nextLine());
                    break;
                case 2:
                    System.out.print("Enter value: ");
                    list.addFirst(sc.nextLine());
                    break;
                case 3:
                    System.out.print("Enter index: ");
                    int indexAdd = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter value: ");
                    list.add(indexAdd, sc.nextLine());
                    break;
                case 4:
                    System.out.print("Enter index: ");
                    int indexGet = sc.nextInt();
                    sc.nextLine();
                    System.out.println(list.get(indexGet));
                    break;
                case 5:
                    System.out.print("Enter index: ");
                    int indexRemove = sc.nextInt();
                    sc.nextLine();
                    list.remove(indexRemove);
                    System.out.println("Removed");
                    break;
                case 6:
                    printList(list);
                    break;
                case 7:
                    list.clear();
                    break;
                case 8:
                    System.out.println("Size: " + list.size());
                    break;
                case 9:
                    System.out.println("Capacity: " + list.capacity());
                    break;
            }
        }

        sc.close();
    }
    public static void printList(MyArrayList list) {
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
    }
}