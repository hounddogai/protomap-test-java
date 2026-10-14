package com.acme.finance.investor.distribution.snapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredDistributionBudgetViews {
    private TieredDistributionBudgetViews() {}

    public static TieredDistributionBudgetView toTieredDistributionBudgetView(TieredDistributionBudget item) {
        return new TieredDistributionBudgetView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredDistributionBudgetView> toTieredDistributionBudgetViews(List<TieredDistributionBudget> items) {
        List<TieredDistributionBudgetView> views = new ArrayList<>();
        for (TieredDistributionBudget item : items) {
            views.add(toTieredDistributionBudgetView(item));
        }
        return views;
    }

    public static double sumTieredDistributionBudgetView(TieredDistributionBudgetView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        double parsedRate = Double.parseDouble(view.rateText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedUpdatedAt + parsedRate + (double) parsedWindowDays;
    }
}
