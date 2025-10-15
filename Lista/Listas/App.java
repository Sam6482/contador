public class App {
    public static void main(String[] args) throws Exception {
        SinglyLinkedList list = new SinglyLinkedList();
        list.printList();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(5);
        list.add(5);
        list.printList();
        
        int Ocurrencias = list.Contar(5);
        System.out.println("El 5 Aparece " + Ocurrencias + "Veces");
    }
}