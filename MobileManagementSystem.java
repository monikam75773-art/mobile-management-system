interface Camera {
    void clickPhoto();
    void recordVideo();
}

class MobileClass implements Camera {
    String mobileName;

    MobileClass(String mobileName) {
        this.mobileName = mobileName;
    }

    public void clickPhoto() {
        System.out.println(mobileName + " is clicking a photo");
    }

    public void recordVideo() {
        System.out.println(mobileName + " is recording a video");
    }
}

public class MobileManagementSystem {
    public static void main(String[] args) {

        MobileClass mobile1 = new MobileClass("Samsung Galaxy");
        MobileClass mobile2 = new MobileClass("iPhone 15");
        MobileClass mobile3 = new MobileClass("OnePlus");

        mobile1.clickPhoto();
        mobile1.recordVideo();

        mobile2.clickPhoto();
        mobile2.recordVideo();

        mobile3.clickPhoto();
        mobile3.recordVideo();
    }
}