class Mother {
    Child[] children = new Child[5]; 
    public void show() {
        for (int i = 0; i < children.length; i++) {
            System.out.println("Child " + (i+1) + ": " + children[i].getName());
        }
    }
}
