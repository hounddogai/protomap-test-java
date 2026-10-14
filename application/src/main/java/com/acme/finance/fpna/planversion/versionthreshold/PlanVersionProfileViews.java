package com.acme.finance.fpna.planversion.versionthreshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionProfileViews {
    private PlanVersionProfileViews() {}

    public static PlanVersionProfileView toPlanVersionProfileView(PlanVersionProfile item) {
        return new PlanVersionProfileView(
                item.getCode(),
                item.getTitle(),
                String.valueOf(item.isArchived()),
                item.getCurrency(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PlanVersionProfileView> toPlanVersionProfileViews(List<PlanVersionProfile> items) {
        List<PlanVersionProfileView> views = new ArrayList<>();
        for (PlanVersionProfile item : items) {
            views.add(toPlanVersionProfileView(item));
        }
        return views;
    }

    public static double sumPlanVersionProfileView(PlanVersionProfileView view) {
        double parsedRate = Double.parseDouble(view.rate());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return parsedRate + parsedCeiling;
    }
}
