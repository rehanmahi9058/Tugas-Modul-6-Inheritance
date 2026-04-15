public class MahasiswaFILKOM extends Manusia{
    private String nim;
    private double ipk;

    public MahasiswaFILKOM(String nama, String nik, boolean jenisKelamin, boolean menikah, String nim, double ipk){
        super(nama, nik, jenisKelamin, menikah);
        this.nim = nim;
        this.ipk = ipk;
    }

    public void setnim(String nim){this.nim = nim;}
    public void setIPK(double ipk){this.ipk = ipk;}

    public String getNIM(){return nim;}
    public double getIPK(){return ipk;}

    public String getStatus(){
        String angkatan = "20" + nim.substring(0,2);
        String prodi;
        switch (nim.substring(6,7)){
            case "2" : prodi ="Teknik Informatika"; break;
            case "3" : prodi ="Teknik Komputer"; break;
            case "4" : prodi ="Sistem Informasi"; break;
            case "6" : prodi ="Pendidikan Teknologi Informasi"; break;
            case "7" : prodi ="Teknologi Informasi"; break;
            default : prodi = null; break;
        }
        return prodi + ", " + angkatan;
    }
    public double getBeasiswa(){
        if(ipk>3.0){
            if(ipk>3.5){return 75;}
            else{return 50;}
        } return 0;
    }
    @Override
    public double getPendapatan(){
        return getTunjangan() + getBeasiswa();
    }
    @Override
    public String toString(){
        return super.toString() +", NIM : " +  nim +", IPK : "+ ipk + ", Status : "+ getStatus();
    }
}
