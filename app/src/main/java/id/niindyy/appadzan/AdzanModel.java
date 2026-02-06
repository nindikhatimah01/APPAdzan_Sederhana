package id.niindyy.appadzan;

public class AdzanModel {

    public String negara;
    public String qori;
    public int audioResId;
    public int flagResId;
    public String[] arabText;
    public String[] latinText;
    public int[] delay;
    public String waktuSubuh;
    public String waktuDzuhur;
    public String waktuAshar;
    public String waktuMaghrib;
    public String waktuIsya;

    // ✅ Constructor kosong (tetap diperlukan)
    public AdzanModel() {}

    // ✅ Constructor sesuai AdzanData.java
    public AdzanModel(
            String negara,
            String qori,
            int audioResId,
            int flagResId,
            String[] arabText,
            String[] latinText,
            int[] delay
    ) {
        this.negara = negara;
        this.qori = qori;
        this.audioResId = audioResId;
        this.flagResId = flagResId;
        this.arabText = arabText;
        this.latinText = latinText;
        this.delay = delay;
    }
}
