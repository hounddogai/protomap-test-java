package com.acme.finance.fpna.variance.variancebundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictVarianceThresholdViews {
    private StrictVarianceThresholdViews() {}

    public static StrictVarianceThresholdView toStrictVarianceThresholdView(StrictVarianceThreshold item) {
        return new StrictVarianceThresholdView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isActive()),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictVarianceThresholdView> toStrictVarianceThresholdViews(List<StrictVarianceThreshold> items) {
        List<StrictVarianceThresholdView> views = new ArrayList<>();
        for (StrictVarianceThreshold item : items) {
            views.add(toStrictVarianceThresholdView(item));
        }
        return views;
    }

    public static double sumStrictVarianceThresholdView(StrictVarianceThresholdView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedScore = Double.parseDouble(view.score());
        return parsedMinimum + parsedBudget + parsedScore;
    }
}
