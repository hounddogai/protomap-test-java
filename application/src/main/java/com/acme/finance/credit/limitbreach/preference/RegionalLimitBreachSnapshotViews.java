package com.acme.finance.credit.limitbreach.preference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalLimitBreachSnapshotViews {
    private RegionalLimitBreachSnapshotViews() {}

    public static RegionalLimitBreachSnapshotView toRegionalLimitBreachSnapshotView(RegionalLimitBreachSnapshot item) {
        return new RegionalLimitBreachSnapshotView(
                item.getCode(),
                item.getLabel(),
                item.getSource(),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalLimitBreachSnapshotView> toRegionalLimitBreachSnapshotViews(List<RegionalLimitBreachSnapshot> items) {
        List<RegionalLimitBreachSnapshotView> views = new ArrayList<>();
        for (RegionalLimitBreachSnapshot item : items) {
            views.add(toRegionalLimitBreachSnapshotView(item));
        }
        return views;
    }

    public static double sumRegionalLimitBreachSnapshotView(RegionalLimitBreachSnapshotView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedLimit = Integer.parseInt(view.limit());
        return (double) parsedUpdatedAt + parsedFxRate + (double) parsedLimit;
    }
}
