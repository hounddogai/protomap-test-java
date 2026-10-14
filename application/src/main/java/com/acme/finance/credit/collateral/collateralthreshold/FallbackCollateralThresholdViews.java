package com.acme.finance.credit.collateral.collateralthreshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackCollateralThresholdViews {
    private FallbackCollateralThresholdViews() {}

    public static FallbackCollateralThresholdView toFallbackCollateralThresholdView(FallbackCollateralThreshold item) {
        return new FallbackCollateralThresholdView(
                item.getCode(),
                item.getLabel(),
                item.getTimezone(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackCollateralThresholdView> toFallbackCollateralThresholdViews(List<FallbackCollateralThreshold> items) {
        List<FallbackCollateralThresholdView> views = new ArrayList<>();
        for (FallbackCollateralThreshold item : items) {
            views.add(toFallbackCollateralThresholdView(item));
        }
        return views;
    }

    public static double sumFallbackCollateralThresholdView(FallbackCollateralThresholdView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedRetries + parsedMaximum + (double) parsedRevision;
    }
}
