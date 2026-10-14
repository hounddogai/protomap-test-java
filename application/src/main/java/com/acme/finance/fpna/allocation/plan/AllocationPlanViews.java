package com.acme.finance.fpna.allocation.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationPlanViews {
    private AllocationPlanViews() {}

    public static AllocationPlanView toAllocationPlanView(AllocationPlan item) {
        return new AllocationPlanView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 64),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getTitle(),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationPlanView> toAllocationPlanViews(List<AllocationPlan> items) {
        List<AllocationPlanView> views = new ArrayList<>();
        for (AllocationPlan item : items) {
            views.add(toAllocationPlanView(item));
        }
        return views;
    }

    public static double sumAllocationPlanView(AllocationPlanView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedRate = Double.parseDouble(view.rate());
        return parsedFxRate + (double) parsedDurationMinutes + parsedRate;
    }
}
