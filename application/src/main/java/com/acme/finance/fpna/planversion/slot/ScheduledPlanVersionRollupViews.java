package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledPlanVersionRollupViews {
    private ScheduledPlanVersionRollupViews() {}

    public static ScheduledPlanVersionRollupView toScheduledPlanVersionRollupView(ScheduledPlanVersionRollup item) {
        return new ScheduledPlanVersionRollupView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getLabel(), 120),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledPlanVersionRollupView> toScheduledPlanVersionRollupViews(List<ScheduledPlanVersionRollup> items) {
        List<ScheduledPlanVersionRollupView> views = new ArrayList<>();
        for (ScheduledPlanVersionRollup item : items) {
            views.add(toScheduledPlanVersionRollupView(item));
        }
        return views;
    }

    public static double sumScheduledPlanVersionRollupView(ScheduledPlanVersionRollupView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedAmount = Double.parseDouble(view.amount());
        return (double) parsedCapacity + parsedThreshold + parsedAmount;
    }
}
