package com.acme.finance.closeops.accrual.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyAccrualAdjustmentViews {
    private LegacyAccrualAdjustmentViews() {}

    public static LegacyAccrualAdjustmentView toLegacyAccrualAdjustmentView(LegacyAccrualAdjustment item) {
        return new LegacyAccrualAdjustmentView(
                item.getCode(),
                item.getTitle(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getSummary(),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getEndsAt()),
                item.getTimezone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyAccrualAdjustmentView> toLegacyAccrualAdjustmentViews(List<LegacyAccrualAdjustment> items) {
        List<LegacyAccrualAdjustmentView> views = new ArrayList<>();
        for (LegacyAccrualAdjustment item : items) {
            views.add(toLegacyAccrualAdjustmentView(item));
        }
        return views;
    }

    public static double sumLegacyAccrualAdjustmentView(LegacyAccrualAdjustmentView view) {
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        double parsedCost = Double.parseDouble(view.cost());
        double parsedExposure = Double.parseDouble(view.exposureText());
        return parsedFxRate + parsedCost + parsedExposure;
    }
}
