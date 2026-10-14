package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveAmortizationAdjustmentViews {
    private AdaptiveAmortizationAdjustmentViews() {}

    public static AdaptiveAmortizationAdjustmentView toAdaptiveAmortizationAdjustmentView(AdaptiveAmortizationAdjustment item) {
        return new AdaptiveAmortizationAdjustmentView(
                item.getCode(),
                item.getTitle(),
                String.valueOf(item.isPinned()),
                item.getPhone(),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getVersion()),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveAmortizationAdjustmentView> toAdaptiveAmortizationAdjustmentViews(List<AdaptiveAmortizationAdjustment> items) {
        List<AdaptiveAmortizationAdjustmentView> views = new ArrayList<>();
        for (AdaptiveAmortizationAdjustment item : items) {
            views.add(toAdaptiveAmortizationAdjustmentView(item));
        }
        return views;
    }

    public static double sumAdaptiveAmortizationAdjustmentView(AdaptiveAmortizationAdjustmentView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedVersion = Integer.parseInt(view.version());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedUpdatedAt + (double) parsedVersion + parsedWeight;
    }
}
