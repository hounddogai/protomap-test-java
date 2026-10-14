package com.acme.finance.investor.distribution.target;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionCheckpointViews {
    private DistributionCheckpointViews() {}

    public static DistributionCheckpointView toDistributionCheckpointView(DistributionCheckpoint item) {
        return new DistributionCheckpointView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionCheckpointView> toDistributionCheckpointViews(List<DistributionCheckpoint> items) {
        List<DistributionCheckpointView> views = new ArrayList<>();
        for (DistributionCheckpoint item : items) {
            views.add(toDistributionCheckpointView(item));
        }
        return views;
    }

    public static double sumDistributionCheckpointView(DistributionCheckpointView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        double parsedAmount = Double.parseDouble(view.amountText());
        return parsedScore + parsedAmount;
    }
}
