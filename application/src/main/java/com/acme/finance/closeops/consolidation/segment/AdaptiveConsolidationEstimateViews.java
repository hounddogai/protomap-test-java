package com.acme.finance.closeops.consolidation.segment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveConsolidationEstimateViews {
    private AdaptiveConsolidationEstimateViews() {}

    public static AdaptiveConsolidationEstimateView toAdaptiveConsolidationEstimateView(AdaptiveConsolidationEstimate item) {
        return new AdaptiveConsolidationEstimateView(
                item.getCode(),
                item.getTitle(),
                item.getCurrency(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getChannel(),
                Integer.toString(item.getBatchSize()),
                item.getName(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveConsolidationEstimateView> toAdaptiveConsolidationEstimateViews(List<AdaptiveConsolidationEstimate> items) {
        List<AdaptiveConsolidationEstimateView> views = new ArrayList<>();
        for (AdaptiveConsolidationEstimate item : items) {
            views.add(toAdaptiveConsolidationEstimateView(item));
        }
        return views;
    }

    public static double sumAdaptiveConsolidationEstimateView(AdaptiveConsolidationEstimateView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return parsedExposure + (double) parsedBatchSize;
    }
}
