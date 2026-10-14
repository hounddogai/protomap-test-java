package com.acme.finance.investor.nav.template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredNavThresholdViews {
    private TieredNavThresholdViews() {}

    public static TieredNavThresholdView toTieredNavThresholdView(TieredNavThreshold item) {
        return new TieredNavThresholdView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredNavThresholdView> toTieredNavThresholdViews(List<TieredNavThreshold> items) {
        List<TieredNavThresholdView> views = new ArrayList<>();
        for (TieredNavThreshold item : items) {
            views.add(toTieredNavThresholdView(item));
        }
        return views;
    }

    public static double sumTieredNavThresholdView(TieredNavThresholdView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        double parsedCost = Double.parseDouble(view.costText());
        int parsedRevision = Integer.parseInt(view.revisionText());
        return (double) parsedBatchSize + parsedCost + (double) parsedRevision;
    }
}
