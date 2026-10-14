package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionBaselineViews {
    private PlanVersionBaselineViews() {}

    public static PlanVersionBaselineView toPlanVersionBaselineView(PlanVersionBaseline item) {
        return new PlanVersionBaselineView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getEntityCode(), 80),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PlanVersionBaselineView> toPlanVersionBaselineViews(List<PlanVersionBaseline> items) {
        List<PlanVersionBaselineView> views = new ArrayList<>();
        for (PlanVersionBaseline item : items) {
            views.add(toPlanVersionBaselineView(item));
        }
        return views;
    }

    public static double sumPlanVersionBaselineView(PlanVersionBaselineView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return parsedMinimum + parsedWeight + parsedApprovalLimit;
    }
}
