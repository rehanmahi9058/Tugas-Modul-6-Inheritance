public class Main{
    public static void main(String[] args) {
        Manusia asep = new Manusia("Asep", "3579011111110001",true,true);
        System.out.println(asep.toString());
        Manusia alita = new Manusia("Alita","3579011111110002",false,true);
        System.out.println(alita.toString());
        Manusia budi = new Manusia("Budi", "3579011111110003", true, false);
        System.out.println(budi.toString()); 
        System.out.println();

        Manusia mochammad = new MahasiswaFILKOM("Mochammad","3579011712060004", true, false, "255150701111011", 3.8);
        System.out.println(mochammad.toString());
        Manusia raihan = new MahasiswaFILKOM("Raihan", "35790117122060002", true, false, "225150201111011", 3.4);
        System.out.println(raihan.toString());
        Manusia mahi = new MahasiswaFILKOM("Mahi", "3579011712060006", true, false, "265150401111011", 2.9);
        System.out.println(mahi.toString());
        System.out.println();

        Pekerja pegawai1 = new Pekerja("Yanto","3579011234560001",true,true,1000.0, 2024, 4, 1, 2);
        System.out.println(pegawai1.toString());
        Pekerja pegawai2 = new Pekerja("Ujang","3579011234560003",true,true,2000.0, 2017, 4, 1, 0);
        System.out.println(pegawai2.toString());
        Pekerja pegawai3 = new Pekerja("Wahyu","3579011234560005",true,true,5000.0, 2006, 4, 1, 10);
        System.out.println(pegawai3.toString());
        System.out.println();

        Manager manager = new Manager("Joko", "3579011232120001", true, true, 7500, 2011, 4, 1, 0, "Departemen Sistem Informasi");
        System.out.println(manager.toString());
    }
}