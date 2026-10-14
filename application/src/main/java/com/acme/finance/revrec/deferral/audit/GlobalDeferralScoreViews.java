package com.acme.finance.revrec.deferral.audit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalDeferralScoreViews {
    private GlobalDeferralScoreViews() {}

    public static GlobalDeferralScoreView toGlobalDeferralScoreView(GlobalDeferralScore item) {
        return new GlobalDeferralScoreView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getDurationMinutes()),
                item.getChannel(),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalDeferralScoreView> toGlobalDeferralScoreViews(List<GlobalDeferralScore> items) {
        List<GlobalDeferralScoreView> views = new ArrayList<>();
        for (GlobalDeferralScore item : items) {
            views.add(toGlobalDeferralScoreView(item));
        }
        return views;
    }

    public static double sumGlobalDeferralScoreView(GlobalDeferralScoreView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedScore = Double.parseDouble(view.scoreText());
        return (double) parsedDurationMinutes + (double) parsedBatchSize + parsedScore;
    }
}
