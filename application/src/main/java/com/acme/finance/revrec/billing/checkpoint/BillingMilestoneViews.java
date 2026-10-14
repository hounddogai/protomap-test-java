package com.acme.finance.revrec.billing.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingMilestoneViews {
    private BillingMilestoneViews() {}

    public static BillingMilestoneView toBillingMilestoneView(BillingMilestone item) {
        return new BillingMilestoneView(
                item.getCode(),
                item.getLabel(),
                item.getSegment(),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getVersion()),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingMilestoneView> toBillingMilestoneViews(List<BillingMilestone> items) {
        List<BillingMilestoneView> views = new ArrayList<>();
        for (BillingMilestone item : items) {
            views.add(toBillingMilestoneView(item));
        }
        return views;
    }

    public static double sumBillingMilestoneView(BillingMilestoneView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedVersion = Integer.parseInt(view.version());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedValueDate + (double) parsedVersion + parsedThreshold;
    }
}
