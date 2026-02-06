package id.niindyy.appadzan;

import android.media.MediaPlayer;
import android.os.*;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.*;

import com.google.android.gms.ads.*;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    TextView txtNegaraHeader, txtQoriHeader;
    TextView txtArab, txtLatin, visualizerView;
    Button btnPlay;
    RecyclerView recyclerView;
    MediaPlayer mediaPlayer;
    AdView adView;
    TextView txtPrayerTimes;


    AdzanModel selected;
    int textIndex = 0;
    Handler textHandler = new Handler(Looper.getMainLooper());


    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        txtArab = findViewById(R.id.txtArab);
        txtLatin = findViewById(R.id.txtLatin);
        btnPlay = findViewById(R.id.btnPlay);
        recyclerView = findViewById(R.id.listAdzan);
        visualizerView = findViewById(R.id.visualizerView);
        adView = findViewById(R.id.adView);
        txtNegaraHeader = findViewById(R.id.txtNegara);
        txtQoriHeader = findViewById(R.id.txtQori);
        txtPrayerTimes = findViewById(R.id.txtPrayerTimes);



        // AdMob
        MobileAds.initialize(this);
        adView.loadAd(new AdRequest.Builder().build());

        // ✅ Load data dari AdzanData
        List<AdzanModel> list = AdzanData.getList();

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new AdzanAdapter(list, data -> {
            selected = data;
            txtArab.setText(data.arabText[0]);
            txtLatin.setText(data.latinText[0]);

            PrayerTimeService.getPrayerTimes(
                    this,
                    data.negara,   // nama negara/kota
                    result -> txtPrayerTimes.setText(result)
            );
        }));

        btnPlay.setOnClickListener(v -> {
            if (selected == null) return;

            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                stopPlayer();
            } else {
                playAdzan(selected);
            }
        });
    }

    // ================= MAIN PLAYER =================

    void playAdzan(AdzanModel data) {
        mediaPlayer = MediaPlayer.create(this, data.audioResId);
        mediaPlayer.start();

        visualizerView.setVisibility(View.VISIBLE);
        visualizerView.setText("🔊 Audio Playing...");

        textIndex = 0;
        runTextSequence(data);

        mediaPlayer.setOnCompletionListener(mp -> stopPlayer());
    }

    void stopPlayer() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
        textHandler.removeCallbacksAndMessages(null);
        visualizerView.setVisibility(View.INVISIBLE);
    }

    // ================= TEXT SYNCHRONIZER =================

    void runTextSequence(AdzanModel data) {
        if (textIndex >= data.arabText.length) return;

        txtArab.setText(data.arabText[textIndex]);
        txtLatin.setText(data.latinText[textIndex]);

        int delay = data.delay[textIndex];
        textIndex++;

        textHandler.postDelayed(() -> runTextSequence(data), delay);
    }
}
