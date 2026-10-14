package com.acme.finance.cashmgmt.liquidity.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingLiquidityVarianceViews {
    private PendingLiquidityVarianceViews() {}

    public static PendingLiquidityVarianceView toPendingLiquidityVarianceView(PendingLiquidityVariance item) {
        return new PendingLiquidityVarianceView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingLiquidityVarianceView> toPendingLiquidityVarianceViews(List<PendingLiquidityVariance> items) {
        List<PendingLiquidityVarianceView> views = new ArrayList<>();
        for (PendingLiquidityVariance item : items) {
            views.add(toPendingLiquidityVarianceView(item));
        }
        return views;
    }

    public static double sumPendingLiquidityVarianceView(PendingLiquidityVarianceView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedWeight = Double.parseDouble(view.weight());
        return parsedMaximum + parsedWeight;
    }
}
