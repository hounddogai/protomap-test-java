package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionMilestoneViews {
    private PlanVersionMilestoneViews() {}

    public static PlanVersionMilestoneView toPlanVersionMilestoneView(PlanVersionMilestone item) {
        return new PlanVersionMilestoneView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getCapacity()),
                Text.truncate(item.getExternalRef(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getStartsAt()),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PlanVersionMilestoneView> toPlanVersionMilestoneViews(List<PlanVersionMilestone> items) {
        List<PlanVersionMilestoneView> views = new ArrayList<>();
        for (PlanVersionMilestone item : items) {
            views.add(toPlanVersionMilestoneView(item));
        }
        return views;
    }

    public static double sumPlanVersionMilestoneView(PlanVersionMilestoneView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return parsedDiscount + (double) parsedCapacity + parsedMaximum;
    }
}
