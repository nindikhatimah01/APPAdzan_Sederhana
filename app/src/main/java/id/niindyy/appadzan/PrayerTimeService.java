package id.niindyy.appadzan;

import android.content.Context;
import com.android.volley.*;
import com.android.volley.toolbox.*;
import org.json.*;

public class PrayerTimeService {

    public interface Callback {
        void onResult(String resultText);
    }

    public static void getPrayerTimes(Context ctx, String city, Callback callback) {

        // API gratis global (AlAdhan) — tidak butuh API key
        String url = "https://api.aladhan.com/v1/timingsByCity?city="
                + city + "&country=Indonesia&method=2";

        RequestQueue queue = Volley.newRequestQueue(ctx);

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET, url, null,
                response -> {
                    try {
                        JSONObject timings = response
                                .getJSONObject("data")
                                .getJSONObject("timings");

                        String subuh = timings.getString("Fajr");
                        String dzuhur = timings.getString("Dhuhr");
                        String ashar = timings.getString("Asr");
                        String maghrib = timings.getString("Maghrib");
                        String isya = timings.getString("Isha");

                        String result =
                                "Subuh  : " + subuh + "\n" +
                                        "Dzuhur : " + dzuhur + "\n" +
                                        "Ashar  : " + ashar + "\n" +
                                        "Maghrib: " + maghrib + "\n" +
                                        "Isya   : " + isya;

                        callback.onResult(result);

                    } catch (Exception e) {
                        callback.onResult("Gagal membaca jadwal");
                    }
                },
                error -> callback.onResult("Gagal mengambil jadwal")
        );

        queue.add(request);
    }
}
