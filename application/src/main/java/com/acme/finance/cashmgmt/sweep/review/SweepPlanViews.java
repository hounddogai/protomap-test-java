package com.acme.finance.cashmgmt.sweep.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SweepPlanViews {
    private SweepPlanViews() {}

    public static SweepPlanView toSweepPlanView(SweepPlan item) {
        return new SweepPlanView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                item.getLedgerCode(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SweepPlanView> toSweepPlanViews(List<SweepPlan> items) {
        List<SweepPlanView> views = new ArrayList<>();
        for (SweepPlan item : items) {
            views.add(toSweepPlanView(item));
        }
        return views;
    }

    public static double sumSweepPlanView(SweepPlanView view) {
        double parsedCost = Double.parseDouble(view.cost());
        return parsedCost;
    }
}
