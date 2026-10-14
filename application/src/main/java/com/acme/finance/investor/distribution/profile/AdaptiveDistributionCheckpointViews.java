package com.acme.finance.investor.distribution.profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveDistributionCheckpointViews {
    private AdaptiveDistributionCheckpointViews() {}

    public static AdaptiveDistributionCheckpointView toAdaptiveDistributionCheckpointView(AdaptiveDistributionCheckpoint item) {
        return new AdaptiveDistributionCheckpointView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveDistributionCheckpointView> toAdaptiveDistributionCheckpointViews(List<AdaptiveDistributionCheckpoint> items) {
        List<AdaptiveDistributionCheckpointView> views = new ArrayList<>();
        for (AdaptiveDistributionCheckpoint item : items) {
            views.add(toAdaptiveDistributionCheckpointView(item));
        }
        return views;
    }

    public static double sumAdaptiveDistributionCheckpointView(AdaptiveDistributionCheckpointView view) {
        double parsedScore = Double.parseDouble(view.score());
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return parsedScore + parsedFxRate + parsedCeiling;
    }
}
