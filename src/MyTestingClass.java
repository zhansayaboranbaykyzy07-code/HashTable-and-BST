public class MyTestingClass {

    private int id;
    private String name;

    public MyTestingClass(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public int hashCode() {
        int hash = 17;
        hash = 31 * hash + id;
        hash = 31 * hash + (name == null ? 0 : name.hashCode());
        return hash;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MyTestingClass)) return false;

        MyTestingClass other = (MyTestingClass) o;

        if (this.id != other.id) return false;
        if (this.name == null && other.name != null) return false;
        if (this.name != null && !this.name.equals(other.name)) return false;

        return true;
    }
}
