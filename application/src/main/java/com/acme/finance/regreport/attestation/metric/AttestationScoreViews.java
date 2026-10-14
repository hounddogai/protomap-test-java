package com.acme.finance.regreport.attestation.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationScoreViews {
    private AttestationScoreViews() {}

    public static AttestationScoreView toAttestationScoreView(AttestationScore item) {
        return new AttestationScoreView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getUpdatedAt()),
                item.getContactEmail(),
                Text.truncate(item.getPhone(), 80),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationScoreView> toAttestationScoreViews(List<AttestationScore> items) {
        List<AttestationScoreView> views = new ArrayList<>();
        for (AttestationScore item : items) {
            views.add(toAttestationScoreView(item));
        }
        return views;
    }

    public static double sumAttestationScoreView(AttestationScoreView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedWeight = Double.parseDouble(view.weightText());
        double parsedRate = Double.parseDouble(view.rate());
        return (double) parsedEndsAt + parsedWeight + parsedRate;
    }
}
