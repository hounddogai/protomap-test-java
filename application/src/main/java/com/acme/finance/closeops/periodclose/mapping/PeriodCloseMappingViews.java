package com.acme.finance.closeops.periodclose.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseMappingViews {
    private PeriodCloseMappingViews() {}

    public static PeriodCloseMappingView toPeriodCloseMappingView(PeriodCloseMapping item) {
        return new PeriodCloseMappingView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PeriodCloseMappingView> toPeriodCloseMappingViews(List<PeriodCloseMapping> items) {
        List<PeriodCloseMappingView> views = new ArrayList<>();
        for (PeriodCloseMapping item : items) {
            views.add(toPeriodCloseMappingView(item));
        }
        return views;
    }

    public static double sumPeriodCloseMappingView(PeriodCloseMappingView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedScore = Double.parseDouble(view.score());
        return parsedBudget + parsedMargin + parsedScore;
    }
}
