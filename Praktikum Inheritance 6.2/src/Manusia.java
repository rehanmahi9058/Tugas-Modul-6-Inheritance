public class Manusia {
    private String nama;
    private boolean jenisKelamin;
    private String nik;
    private boolean menikah;

    public Manusia(String nama, String nik, boolean jenisKelamin, boolean menikah){
        this.nama = nama;
        this.nik = nik;
        this.jenisKelamin = jenisKelamin;
        this.menikah = menikah;
    }

    public void setNama(String nama){this.nama = nama;}
    public void setJenisKelamin(boolean jk){this.jenisKelamin = jk;}
    public void setNIK(String nik){this.nik = nik;}
    public void setMenikah(boolean menikah){this.menikah = menikah;}

    public String getNama(){return nama;}
    public boolean getJenisKelamin(){return jenisKelamin;}
    public String getNIK(){return nik;}
    public boolean getMenikah(){return menikah;}

    public double getTunjangan(){
        if(menikah==true){
            if(jenisKelamin == true){return 25;}
            else{return 20;}
        }else{return 15;}
    }
    public double getPendapatan(){
        return getTunjangan();
    }
    @Override
    public String toString(){
        String jk;
        if(jenisKelamin == true){ jk="laki-laki";}
        else{jk = "perempuan";} 
        return "Nama : " + nama + ", NIK : " + nik + ", Jenis Kelamin : "+ jk +", Pendapatan : $ " +getPendapatan();
    }
}
