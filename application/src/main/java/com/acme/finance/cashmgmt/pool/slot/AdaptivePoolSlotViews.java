package com.acme.finance.cashmgmt.pool.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptivePoolSlotViews {
    private AdaptivePoolSlotViews() {}

    public static AdaptivePoolSlotView toAdaptivePoolSlotView(AdaptivePoolSlot item) {
        return new AdaptivePoolSlotView(
                item.getCode(),
                item.getName(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getFiscalPeriod(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptivePoolSlotView> toAdaptivePoolSlotViews(List<AdaptivePoolSlot> items) {
        List<AdaptivePoolSlotView> views = new ArrayList<>();
        for (AdaptivePoolSlot item : items) {
            views.add(toAdaptivePoolSlotView(item));
        }
        return views;
    }

    public static double sumAdaptivePoolSlotView(AdaptivePoolSlotView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedScore + (double) parsedQuantity + parsedBudget;
    }
}
