/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package assignment3;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author info
 * @param <E>
 */
public class OrderedGeneralTree<E> extends AbstractTree<E> {
    //BU CLASSTA YINE BIR TREE METHODU YAZACAGIMIZ ICIN YENI BIR TREE YAPISI KURMAMIZ LAZIM
    //BUNUN ICIN DE NESTED NODE CLASS YAZIYORUZ BIZDEN ISTENEN DEGISKEN VE VERILERLE
    //CLASSIN GENELINDE DE REMOVE ICIN TUM SENARYOLARI DIKKATE ALIYORUZ TUM SENARYOLARI DENIYROUZ
    //
    protected static class Node<E> implements Position<E> {
        //bizden istenilen 4 adet degiskeni olusturuyoruz
        //kendisini, parentini, ilk cocugu ve sonraki elemani tanimlariz
        private E element;
        private Node<E> parent;
        private Node<E> firstChild;
        private Node<E> nextSibling;
        //bu degiskenlerin ilk degerlerini kednilerine esitleyerek basic constructor yaziyoruz 
        public Node(E element, Node<E> parent, Node<E> firstChild, Node<E> nextSibling) {
            this.element = element;
            this.parent = parent;
            this.firstChild = firstChild;
            this.nextSibling = nextSibling;
        }
        //olusturdugumuz degiskenleri istedigimiz zaman erisip cagirabilmek icin get metodu yaziyoruz
        @Override
        public E getElement() {
            return element;
        }
        //olusturdugumuz degiskenleri istedigimiz zaman erisip degistirebilmek setleyebilmek icin set metodu yaziyoruz
        public void setElement(E element) {
            this.element = element;
        }
        //olusturdugumuz degiskenleri istedigimiz zaman erisip cagirabilmek icin get metodu yaziyoruz
        public Node<E> getParent() {
            return parent;
        }
        //olusturdugumuz degiskenleri istedigimiz zaman erisip degistirebilmek setleyebilmek icin set metodu yaziyoruz
        public void setParent(Node<E> parent) {
            this.parent = parent;
        }
        //olusturdugumuz degiskenleri istedigimiz zaman erisip cagirabilmek icin get metodu yaziyoruz
        public Node<E> getFirstChild() {
            return firstChild;
        }
        //olusturdugumuz degiskenleri istedigimiz zaman erisip degistirebilmek setleyebilmek icin set metodu yaziyoruz
        public void setFirstChild(Node<E> firstChild) {
            this.firstChild = firstChild;
        }
        //olusturdugumuz degiskenleri istedigimiz zaman erisip cagirabilmek icin get metodu yaziyoruz
        public Node<E> getNextSibling() {
            return nextSibling;
        }
        //olusturdugumuz degiskenleri istedigimiz zaman erisip degistirebilmek setleyebilmek icin set metodu yaziyoruz
        public void setNextSibling(Node<E> nextSibling) {
            this.nextSibling = nextSibling;
        }
    }
    // agacin kokunu tutan degisken
    protected Node<E> root = null;
    // agactaki toplam dugum sayisini tutan degisken
    protected int size = 0;
    //basic constructorumuz
    public OrderedGeneralTree() {}
    
    // disaridan gelen position nesnesinin bizim node sinifimizdan olup olmadigini
    // ve agactan silinip silinmedigini kontrol eder
    // gonderdiginiz tree classlarindan faydalanarak bunu kullandim
    protected Node<E> validate(Position<E> p) throws IllegalArgumentException {
    if (!(p instanceof Node))
      throw new IllegalArgumentException("Not valid position type");
    Node<E> node = (Node<E>) p;       // safe cast
    if (node.getParent() == node)     // our convention for defunct node
      throw new IllegalArgumentException("p is no longer in the tree");
    return node;
    }
    // agacin eleman sayisini dondurur
    @Override
    public int size() {
        return size;
    }
    // agacin kokunu dondurur
    @Override
    public Position<E> root() {
        return root;
    }
    // verilen pozisyonun ebeveynini dondurur
    @Override
    public Position<E> parent(Position<E> p) throws IllegalArgumentException {
       Node<E> node = validate(p);
        return node.getParent(); 
    }
    // verilen pozisyonun tum cocuklarini bir liste olarak dondurur
    // mantik olarak ilk cocuktan basla sonra sirayla tum siblingleri don
    @Override
    public Iterable<Position<E>> children(Position<E> p) {
        Node<E> node = validate(p);
        List<Position<E>> snapshot = new ArrayList<>();
        //ilk cocugu current nesnemize atiyoruz
        //sonrasinda dolasirken erisim icin
        Node<E> currentChild = node.getFirstChild();
        while(currentChild != null){
            //listeye ekleyip siradaki siblinge gecilir
            snapshot.add(currentChild);
            currentChild = currentChild.nextSibling;
        }
        return snapshot;
    }
    // agaca kok ekler
    // eger agac zaten doluysa null doner
    public Position<E> addRoot(E e) throws IllegalArgumentException{
        // eger agac doluysa islem yapma, null don
        if(!isEmpty()){
            return null;
        }
        //koku olustur parent yok, cocugu yok, siblingi yok
        root = new Node<>(e,null,null,null);
        // boyutu 1 yapariz cunku kok olusturduk
        size = 1;
        return root;
    }
    // verilen p pozisyonunun altina yeni bir cocuk ekler
    // cocuklar eklenme sirasina gore dizilir
    public Position<E> addChild(Position<E> p, E e) throws IllegalArgumentException{
        Node<E> parent = validate(p);
        //yeni cocugu olustur parentini atariz
        Node<E> child = new Node<>(e,parent,null,null);
        //cocuk var mi kontrolu
        if(parent.getFirstChild() == null){
            parent.setFirstChild(child);
        }
        //eger varsa son cocuga kadar in
        else{
            //ilk cocuktan basla
            Node<E> currentChild = parent.getFirstChild();
            //son cocuga kadar donguyu devam ettiririz
            //getNextSibling null olana kadar ilerliyoruz
            while (currentChild.getNextSibling() != null) {
                currentChild = currentChild.getNextSibling();
            }
            //son cocugun next siblingini ekledigimiz child yap
            currentChild.setNextSibling(child);
        }
        //ekledigimiz icin eleman sayisini 1 arttiriz
        size++;
        return child;
    }
    public E remove(Position<E> p) throws IllegalArgumentException{
        Node<E> removed = validate(p);
        //p'miz nullsa kok oldugu anlamina gelir
        //null dondururuz
        if(removed == root){
            return null;
        }
        //element degiskenimizi E turunde ve digerlerini de Node turunde olusturdugumuz icin
        //remvoe methounda cagirirken tek tek yazmamak icin 
        //bu method icinde de birer degiskenlere atadik ki erismemiz kolay olsun istedigimizde kullanabilelim
        E removedElement = removed.getElement();
        Node<E> parent = removed.getParent();
        Node<E> first = removed.getFirstChild();
        Node<E> next = removed.getNextSibling();
        //ileride ihtiyacimiz olacak yeni degisklenleri
        //bu degiskenlerin constructoriu olmadigi icin 
        //null basic degeri vererek olusturuyoruz ki ilk degerleri atanmis olsun
        Node<E> prevSibling = null;
        Node<E> lastChild = null;
        //boolean degerler olusturmamizin sebebi ileride kullanacagimiz statelerde
        //bu boolean degiskenleri kontrol mekanizmasi olarak kullanacagiz
        boolean hasChildren = false;
        boolean isFirstChild = false;
        //cocuk olup olmadigini kontrol ediyoruz
        //eger varsa hasChildi trueya ceviriyoruz
        if(first != null){
            hasChildren = true;
        }else{
            //eger dcocuk yoksa false kalmaya devam ediyor
            //bundan sonraki statelerde hasChildrten ile kontrol edip
            //cocugunun olup olmamasi durumuna gore islemler yaptiracagiz
            hasChildren = false;
        }
        //silmek istedigimiz deger ilk cocuk mu diye bakiyoruz
        if(parent.getFirstChild() == removed){
            //ilk cocuk degiskeninii trueya ceviriyoruz sonra da 
            //onceki kardesi olmadigi icin null dondurmeye devam ediyoruz
            isFirstChild = true;
            prevSibling = null;
        }else{
            //ilk cocuk degilsek ya ortalardan bi cocuguz ya da en sondaki cocuguz
            //o yuzden tum cocuklari dolasmamiz gerekiyor
            isFirstChild = false;
            Node<E> walker = parent.getFirstChild();
            //prevSiblingi bulmak icin bir dongu yapip walkerla tek tek 
            //next yaparak elemanlari dolasiyoruz ta ki p istedigimize esit olana kadar
            //pnin oncesindeki kardesini de tutabilmek icin prevSiblinge walkerimizi atiyoruz
            while(walker != null){
                if(walker.getNextSibling() == removed){
                    //prev degerini saklayabilmek icin bunu yapttik
                    prevSibling = walker;
                    break;
                }
                //walkeri ilerletmek icin nextini kendisine esitliyoruz
                walker = walker.getNextSibling();
            }
        }
        //son cocugu bulabilmek icin bir dongu yapiyoruz
        //nextimiz null gosterene kadar cocuklar arasinda aramaya devam ediyrouz
        if(hasChildren == true){
            Node<E> walker = first;
            while(walker.getNextSibling() != null){
                walker = walker.getNextSibling();
            }
            //donguden ciktiktan sonra walkerimiz son deger olarak kalir
            //ve o da son cocugumuz oldugu anlamina gelir
            lastChild = walker;
        }
        //sildigimiz p'nin cocuklari varsa bu cocuklari p'nin parentina atamamiz lazim
        if(hasChildren == true){
            //ilk cocuktan baslayarak bitene kadar tum kardesleri dolasiriz
            Node<E> updater = first;
            while(updater != null){
                //burada pden baglari koparip p'nin parentina atariz
                updater.setParent(parent);
                updater = updater.getNextSibling();
            }
        }
        //p dugumumuzun hic cocugu yoksa ve kendisi de parentinin ilk cocuguysa
        //first child olarak onu degil de onun nextSiblingini fostermesini isityoruz
        //aradaki baglari koparip bir sonraki degere o baglari bagliyoruz
        if(hasChildren == false){
            if(isFirstChild == true){
                parent.setFirstChild(next);
            }
        }
        //p dugumumuzun hic cocugu yoksa ve kendisi de parentinin ilk cocugu degilse
        //prev sibling p yi degil next siblingi gostersin isiyoruz 
        //aradaki baglari koparip bir sonraki degere o baglari bagliyoruz
        if(hasChildren == false){
            if(isFirstChild == false){
                //p nin solundaki node p nin sagindaki node ile baglanir
                prevSibling.setNextSibling(next);
            }
        }
        //p dugumunun cocugu varsa ve kendisi de parentinin ilk cocuguysa
        //p dugumunu sildikten sonra p dugumunun cocuklarini p'nin parentina bagliyoruz
        //parent ile p'nin en sol cocugu arasinda bag kurariz
        if(hasChildren == true){
            if(isFirstChild == true){
                //parentin yeni ilk cocugu p'nin ilk cocugu
                parent.setFirstChild(first);
                //sondaki cocugu p'nin next siblingine baglariz ki 
                //kurala gore baglarin duzeni bozulmasin
                lastChild.setNextSibling(next);
            }
        }
        //p'nin cocugu yani altinda eleman var ama kendisi parentinin ilk cocugu degilse
        //prevSiblingi firstChilda baglariz ki p silindikten sonra da baglar kalsin
        //p tamamen silindikten sonra baglar kopmadan pnin yerine pnin cocuklari gecer
        if(hasChildren == true){
            if(isFirstChild == false){
                //burada da o baglari kopardiktan sonra verilerin kaybolmamasi icin
                //yeni baglarla ayni elemanlari bir uste baglariz ve onlar sibling olur
                prevSibling.setNextSibling(first);
                lastChild.setNextSibling(next);
            }
        }
        //remove methodu oldugundan islem bittikten sonra sizei bir azaltiyoruz
        size--;
        
        removed.setElement(null);//veriyi sil
        removed.setParent(removed);//kendini gosterir yani silinmis olur tamamen
        removed.setFirstChild(null);//cocuklariyla bagini kopar
        removed.setNextSibling(null);//siblingleriyle bagini kopar
        
        return removedElement;
    }
    public void displayTree() {
        //tree bossa ekrana bir sey yazdirmayiz
        if (isEmpty()) {
            System.out.println("Empty Tree!");
            return;
        }
        //kokten basliyoruz yazdirmaya
        //kokun depthi 0
        printNode(root, 0);
    }
    private void printNode(Node<E> node, int depth) {
        //istenen ciktidaki gibi noktali formda yazmamiz icin gereken loop
        for (int i = 0; i < depth; i++) {
            System.out.print(". "); 
        }
        //alt satira geciyoruz ve elemanlari yazdiriyoruz
        System.out.println(node.getElement());

        //ilk cocuktan baslayarak tum elemanlari dolasiyoruz
        Node<E> child = node.getFirstChild();
        
        //child null olana kadar donuyoruz
        while (child != null) { 
            //recursion mantigi burda calisiyor
            //parametre olarak depth + 1 veriyoruz.
            //cocuk parenttan bir fazla daha derinde oldugu icin depth+1 yapiyoruz
            printNode(child, depth + 1);
            //bu bitince siradaki cocuga geciyoruz ve loop bitene kadar boyle tum elemanlari yazdirmis oluyoruz
            child = child.getNextSibling();
        }
    }
}
