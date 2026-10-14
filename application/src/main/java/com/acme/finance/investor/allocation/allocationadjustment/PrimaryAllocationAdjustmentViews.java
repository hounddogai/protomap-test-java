package com.acme.finance.investor.allocation.allocationadjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryAllocationAdjustmentViews {
    private PrimaryAllocationAdjustmentViews() {}

    public static PrimaryAllocationAdjustmentView toPrimaryAllocationAdjustmentView(PrimaryAllocationAdjustment item) {
        return new PrimaryAllocationAdjustmentView(
                item.getCode(),
                item.getName(),
                item.getChannel(),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryAllocationAdjustmentView> toPrimaryAllocationAdjustmentViews(List<PrimaryAllocationAdjustment> items) {
        List<PrimaryAllocationAdjustmentView> views = new ArrayList<>();
        for (PrimaryAllocationAdjustment item : items) {
            views.add(toPrimaryAllocationAdjustmentView(item));
        }
        return views;
    }

    public static double sumPrimaryAllocationAdjustmentView(PrimaryAllocationAdjustmentView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        return (double) parsedAttempts;
    }
}
