package com.acme.finance.credit.limitbreach.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LimitBreachBundleViews {
    private LimitBreachBundleViews() {}

    public static LimitBreachBundleView toLimitBreachBundleView(LimitBreachBundle item) {
        return new LimitBreachBundleView(
                item.getCode(),
                item.getLabel(),
                item.getLedgerCode(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getTimezone(),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LimitBreachBundleView> toLimitBreachBundleViews(List<LimitBreachBundle> items) {
        List<LimitBreachBundleView> views = new ArrayList<>();
        for (LimitBreachBundle item : items) {
            views.add(toLimitBreachBundleView(item));
        }
        return views;
    }

    public static double sumLimitBreachBundleView(LimitBreachBundleView view) {
        double parsedCost = Double.parseDouble(view.costText());
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedRetries = Integer.parseInt(view.retries());
        return parsedCost + parsedThreshold + (double) parsedRetries;
    }
}
