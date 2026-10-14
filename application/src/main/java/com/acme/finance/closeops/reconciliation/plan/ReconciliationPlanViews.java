package com.acme.finance.closeops.reconciliation.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationPlanViews {
    private ReconciliationPlanViews() {}

    public static ReconciliationPlanView toReconciliationPlanView(ReconciliationPlan item) {
        return new ReconciliationPlanView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                String.valueOf(item.isVisible()),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getReviewer(),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationPlanView> toReconciliationPlanViews(List<ReconciliationPlan> items) {
        List<ReconciliationPlanView> views = new ArrayList<>();
        for (ReconciliationPlan item : items) {
            views.add(toReconciliationPlanView(item));
        }
        return views;
    }

    public static double sumReconciliationPlanView(ReconciliationPlanView view) {
        double parsedWeight = Double.parseDouble(view.weightText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return parsedWeight + parsedApprovalLimit + (double) parsedStartsAt;
    }
}
