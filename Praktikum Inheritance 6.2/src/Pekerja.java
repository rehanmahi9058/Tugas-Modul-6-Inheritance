import java.time.LocalDate;
public class Pekerja extends Manusia{
    private double gaji;
    private LocalDate tahunMasuk;
    private int jumlahAnak;

    public Pekerja(String nama, String nik, boolean jenisKelamin, boolean menikah, double gaji, int tahun, int bulan, int hari, int jumlahAnak){
        super(nama, nik, jenisKelamin, menikah);
        this.gaji = gaji;
        this.tahunMasuk = LocalDate.of(tahun, bulan, hari);
        this.jumlahAnak = jumlahAnak;
    }

    public void setGaji(double gaji){this.gaji = gaji;}
    public void setTahunMasuk(int tahunMasuk){this.tahunMasuk = LocalDate.of(tahunMasuk, 1, 1);}
    public void setJumlahAnak(int jumlahAnak){this.jumlahAnak = jumlahAnak;}

    public double getGajiAwal(){return gaji;}
    public LocalDate getTahunMasuk(){return tahunMasuk;}
    public int getJumlahAnak(){return jumlahAnak;}

    public double getBonus(){
        int lamaBekerja = LocalDate.now().getYear() - tahunMasuk.getYear();
        if (lamaBekerja>10) {return gaji * 15/100;}
        else if(lamaBekerja>5){return gaji * 10/100;}
        else{return gaji * 5/100;}
    }
    public double getGaji(){
        return getTunjangan() + (jumlahAnak*20) + getBonus() + gaji ;
    }
    @Override
    public double getPendapatan (){
        return getGaji();
    }
    @Override
    public String toString(){
        return super.toString()+ ", Tahun Masuk : " + tahunMasuk.getYear() + ", Jumlah Anak : " + jumlahAnak + ", Gaji : $ " +  gaji;
    }
}
