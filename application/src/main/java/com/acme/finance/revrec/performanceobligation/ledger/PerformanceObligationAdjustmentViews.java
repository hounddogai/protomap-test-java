package com.acme.finance.revrec.performanceobligation.ledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationAdjustmentViews {
    private PerformanceObligationAdjustmentViews() {}

    public static PerformanceObligationAdjustmentView toPerformanceObligationAdjustmentView(PerformanceObligationAdjustment item) {
        return new PerformanceObligationAdjustmentView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                Text.truncate(item.getReviewer(), 40),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getCreatedAt()),
                item.getSegment(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PerformanceObligationAdjustmentView> toPerformanceObligationAdjustmentViews(List<PerformanceObligationAdjustment> items) {
        List<PerformanceObligationAdjustmentView> views = new ArrayList<>();
        for (PerformanceObligationAdjustment item : items) {
            views.add(toPerformanceObligationAdjustmentView(item));
        }
        return views;
    }

    public static double sumPerformanceObligationAdjustmentView(PerformanceObligationAdjustmentView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedBudget = Double.parseDouble(view.budget());
        return (double) parsedWindowDays + (double) parsedCreatedAt + parsedBudget;
    }
}
