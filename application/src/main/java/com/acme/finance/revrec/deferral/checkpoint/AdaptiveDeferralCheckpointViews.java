package com.acme.finance.revrec.deferral.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveDeferralCheckpointViews {
    private AdaptiveDeferralCheckpointViews() {}

    public static AdaptiveDeferralCheckpointView toAdaptiveDeferralCheckpointView(AdaptiveDeferralCheckpoint item) {
        return new AdaptiveDeferralCheckpointView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Text.truncate(item.getSource(), 80),
                item.getSummary(),
                Text.truncate(item.getFiscalPeriod(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveDeferralCheckpointView> toAdaptiveDeferralCheckpointViews(List<AdaptiveDeferralCheckpoint> items) {
        List<AdaptiveDeferralCheckpointView> views = new ArrayList<>();
        for (AdaptiveDeferralCheckpoint item : items) {
            views.add(toAdaptiveDeferralCheckpointView(item));
        }
        return views;
    }

    public static double sumAdaptiveDeferralCheckpointView(AdaptiveDeferralCheckpointView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        return parsedThreshold;
    }
}
