package com.acme.finance.revrec.billing.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalBillingBudgetViews {
    private RegionalBillingBudgetViews() {}

    public static RegionalBillingBudgetView toRegionalBillingBudgetView(RegionalBillingBudget item) {
        return new RegionalBillingBudgetView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getEndsAt()),
                item.getUnit(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalBillingBudgetView> toRegionalBillingBudgetViews(List<RegionalBillingBudget> items) {
        List<RegionalBillingBudgetView> views = new ArrayList<>();
        for (RegionalBillingBudget item : items) {
            views.add(toRegionalBillingBudgetView(item));
        }
        return views;
    }

    public static double sumRegionalBillingBudgetView(RegionalBillingBudgetView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedTenorDays + parsedFxRate + parsedWeight;
    }
}
