package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackAttestationThresholdViews {
    private FallbackAttestationThresholdViews() {}

    public static FallbackAttestationThresholdView toFallbackAttestationThresholdView(FallbackAttestationThreshold item) {
        return new FallbackAttestationThresholdView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getDurationMinutes()),
                item.getOwnerId(),
                item.getSource(),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackAttestationThresholdView> toFallbackAttestationThresholdViews(List<FallbackAttestationThreshold> items) {
        List<FallbackAttestationThresholdView> views = new ArrayList<>();
        for (FallbackAttestationThreshold item : items) {
            views.add(toFallbackAttestationThresholdView(item));
        }
        return views;
    }

    public static double sumFallbackAttestationThresholdView(FallbackAttestationThresholdView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedVersion = Integer.parseInt(view.version());
        return parsedMargin + (double) parsedDurationMinutes + (double) parsedVersion;
    }
}
