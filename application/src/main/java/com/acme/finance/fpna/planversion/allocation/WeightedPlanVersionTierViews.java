package com.acme.finance.fpna.planversion.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedPlanVersionTierViews {
    private WeightedPlanVersionTierViews() {}

    public static WeightedPlanVersionTierView toWeightedPlanVersionTierView(WeightedPlanVersionTier item) {
        return new WeightedPlanVersionTierView(
                item.getCode(),
                item.getTitle(),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedPlanVersionTierView> toWeightedPlanVersionTierViews(List<WeightedPlanVersionTier> items) {
        List<WeightedPlanVersionTierView> views = new ArrayList<>();
        for (WeightedPlanVersionTier item : items) {
            views.add(toWeightedPlanVersionTierView(item));
        }
        return views;
    }

    public static double sumWeightedPlanVersionTierView(WeightedPlanVersionTierView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return parsedRatio + (double) parsedAttempts;
    }
}
