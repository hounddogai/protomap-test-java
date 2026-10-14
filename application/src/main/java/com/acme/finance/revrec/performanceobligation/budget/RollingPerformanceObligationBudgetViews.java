package com.acme.finance.revrec.performanceobligation.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingPerformanceObligationBudgetViews {
    private RollingPerformanceObligationBudgetViews() {}

    public static RollingPerformanceObligationBudgetView toRollingPerformanceObligationBudgetView(RollingPerformanceObligationBudget item) {
        return new RollingPerformanceObligationBudgetView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getExpiresAt()),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingPerformanceObligationBudgetView> toRollingPerformanceObligationBudgetViews(List<RollingPerformanceObligationBudget> items) {
        List<RollingPerformanceObligationBudgetView> views = new ArrayList<>();
        for (RollingPerformanceObligationBudget item : items) {
            views.add(toRollingPerformanceObligationBudgetView(item));
        }
        return views;
    }

    public static double sumRollingPerformanceObligationBudgetView(RollingPerformanceObligationBudgetView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return parsedMargin + parsedDiscount + (double) parsedExpiresAt;
    }
}
