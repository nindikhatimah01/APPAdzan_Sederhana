package id.niindyy.appadzan;

import android.view.*;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AdzanAdapter extends RecyclerView.Adapter<AdzanAdapter.ViewHolder> {

    List<AdzanModel> list;
    OnItemClick listener;

    public interface OnItemClick {
        void onClick(AdzanModel data);
    }

    public AdzanAdapter(List<AdzanModel> list, OnItemClick listener) {
        this.list = list;
        this.listener = listener;
    }

    // ===== VIEW HOLDER =====
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNegara, txtQori;
        ImageView imgFlag;
        TextView txtWaktu;


        public ViewHolder(View v) {
            super(v);
            txtNegara = v.findViewById(R.id.txtNegaraItem);
            txtWaktu = v.findViewById(R.id.txtWaktuItem);
            txtQori = v.findViewById(R.id.txtQoriItem);
            imgFlag = v.findViewById(R.id.imgFlag);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_adzan, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder h, int position) {
        AdzanModel m = list.get(position);

        h.txtNegara.setText(m.negara);
        h.txtQori.setText(m.qori);
        h.imgFlag.setImageResource(m.flagResId);

        h.itemView.setOnClickListener(v -> listener.onClick(m));

        h.txtWaktu.setText(
                "Subuh " + m.waktuSubuh +
                        " | Dzuhur " + m.waktuDzuhur +
                        " | Ashar " + m.waktuAshar +
                        " | Maghrib " + m.waktuMaghrib +
                        " | Isya " + m.waktuIsya
        );

    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
