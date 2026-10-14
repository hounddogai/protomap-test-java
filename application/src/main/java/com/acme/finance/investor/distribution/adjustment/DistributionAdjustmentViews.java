package com.acme.finance.investor.distribution.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionAdjustmentViews {
    private DistributionAdjustmentViews() {}

    public static DistributionAdjustmentView toDistributionAdjustmentView(DistributionAdjustment item) {
        return new DistributionAdjustmentView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getLabel(), 120),
                Text.truncate(item.getSegment(), 80),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionAdjustmentView> toDistributionAdjustmentViews(List<DistributionAdjustment> items) {
        List<DistributionAdjustmentView> views = new ArrayList<>();
        for (DistributionAdjustment item : items) {
            views.add(toDistributionAdjustmentView(item));
        }
        return views;
    }

    public static double sumDistributionAdjustmentView(DistributionAdjustmentView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedWeight = Double.parseDouble(view.weightText());
        return parsedPrincipal + parsedWeight;
    }
}
