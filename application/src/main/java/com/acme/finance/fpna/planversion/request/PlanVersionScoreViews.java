package com.acme.finance.fpna.planversion.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionScoreViews {
    private PlanVersionScoreViews() {}

    public static PlanVersionScoreView toPlanVersionScoreView(PlanVersionScore item) {
        return new PlanVersionScoreView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getLimit()),
                item.getSegment(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PlanVersionScoreView> toPlanVersionScoreViews(List<PlanVersionScore> items) {
        List<PlanVersionScoreView> views = new ArrayList<>();
        for (PlanVersionScore item : items) {
            views.add(toPlanVersionScoreView(item));
        }
        return views;
    }

    public static double sumPlanVersionScoreView(PlanVersionScoreView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        double parsedDiscount = Double.parseDouble(view.discount());
        return parsedThreshold + (double) parsedExpiresAt + parsedDiscount;
    }
}
