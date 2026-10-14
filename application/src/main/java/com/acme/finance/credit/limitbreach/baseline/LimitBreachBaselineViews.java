package com.acme.finance.credit.limitbreach.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LimitBreachBaselineViews {
    private LimitBreachBaselineViews() {}

    public static LimitBreachBaselineView toLimitBreachBaselineView(LimitBreachBaseline item) {
        return new LimitBreachBaselineView(
                item.getCode(),
                item.getName(),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LimitBreachBaselineView> toLimitBreachBaselineViews(List<LimitBreachBaseline> items) {
        List<LimitBreachBaselineView> views = new ArrayList<>();
        for (LimitBreachBaseline item : items) {
            views.add(toLimitBreachBaselineView(item));
        }
        return views;
    }

    public static double sumLimitBreachBaselineView(LimitBreachBaselineView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedVersion = Integer.parseInt(view.version());
        return parsedExposure + (double) parsedPriority + (double) parsedVersion;
    }
}
