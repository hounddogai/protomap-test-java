package com.acme.finance.closeops.accrual.notice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualMilestoneViews {
    private AccrualMilestoneViews() {}

    public static AccrualMilestoneView toAccrualMilestoneView(AccrualMilestone item) {
        return new AccrualMilestoneView(
                item.getCode(),
                item.getLabel(),
                item.getContactEmail(),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getSegment(),
                item.getCostCenter(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualMilestoneView> toAccrualMilestoneViews(List<AccrualMilestone> items) {
        List<AccrualMilestoneView> views = new ArrayList<>();
        for (AccrualMilestone item : items) {
            views.add(toAccrualMilestoneView(item));
        }
        return views;
    }

    public static double sumAccrualMilestoneView(AccrualMilestoneView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        double parsedScore = Double.parseDouble(view.score());
        double parsedCost = Double.parseDouble(view.cost());
        return (double) parsedGraceDays + parsedScore + parsedCost;
    }
}
