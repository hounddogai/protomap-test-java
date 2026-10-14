package com.acme.finance.closeops.consolidation.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedConsolidationEstimateViews {
    private WeightedConsolidationEstimateViews() {}

    public static WeightedConsolidationEstimateView toWeightedConsolidationEstimateView(WeightedConsolidationEstimate item) {
        return new WeightedConsolidationEstimateView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getPriority()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedConsolidationEstimateView> toWeightedConsolidationEstimateViews(List<WeightedConsolidationEstimate> items) {
        List<WeightedConsolidationEstimateView> views = new ArrayList<>();
        for (WeightedConsolidationEstimate item : items) {
            views.add(toWeightedConsolidationEstimateView(item));
        }
        return views;
    }

    public static double sumWeightedConsolidationEstimateView(WeightedConsolidationEstimateView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedPriority + parsedThreshold;
    }
}
