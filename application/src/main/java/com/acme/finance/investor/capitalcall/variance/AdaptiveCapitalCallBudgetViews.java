package com.acme.finance.investor.capitalcall.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveCapitalCallBudgetViews {
    private AdaptiveCapitalCallBudgetViews() {}

    public static AdaptiveCapitalCallBudgetView toAdaptiveCapitalCallBudgetView(AdaptiveCapitalCallBudget item) {
        return new AdaptiveCapitalCallBudgetView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getTenorDays()),
                Text.truncate(item.getEntityCode(), 40),
                item.getFiscalPeriod(),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveCapitalCallBudgetView> toAdaptiveCapitalCallBudgetViews(List<AdaptiveCapitalCallBudget> items) {
        List<AdaptiveCapitalCallBudgetView> views = new ArrayList<>();
        for (AdaptiveCapitalCallBudget item : items) {
            views.add(toAdaptiveCapitalCallBudgetView(item));
        }
        return views;
    }

    public static double sumAdaptiveCapitalCallBudgetView(AdaptiveCapitalCallBudgetView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedCost = Double.parseDouble(view.costText());
        return (double) parsedRetries + (double) parsedTenorDays + parsedCost;
    }
}
