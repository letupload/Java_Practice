class Hello {

    public static void main(String[] args) {
        System.out.println("Yogesh Nalavade");

        Welcome object = new Welcome();
        object.myprintWelcome();
    }
}

class Welcome {
    public void myprintWelcome() {
        System.out.println("Welcome to Java Programming");
    }
}
