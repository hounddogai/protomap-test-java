package com.acme.finance.fpna.planversion.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionBundleViews {
    private PlanVersionBundleViews() {}

    public static PlanVersionBundleView toPlanVersionBundleView(PlanVersionBundle item) {
        return new PlanVersionBundleView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getEntityCode(),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getQuantity()),
                item.getExternalRef(),
                item.getNotes(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PlanVersionBundleView> toPlanVersionBundleViews(List<PlanVersionBundle> items) {
        List<PlanVersionBundleView> views = new ArrayList<>();
        for (PlanVersionBundle item : items) {
            views.add(toPlanVersionBundleView(item));
        }
        return views;
    }

    public static double sumPlanVersionBundleView(PlanVersionBundleView view) {
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return parsedCeiling + parsedExposure + (double) parsedCreatedAt;
    }
}
