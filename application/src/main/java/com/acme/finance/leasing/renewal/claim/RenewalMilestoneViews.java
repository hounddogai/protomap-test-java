package com.acme.finance.leasing.renewal.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalMilestoneViews {
    private RenewalMilestoneViews() {}

    public static RenewalMilestoneView toRenewalMilestoneView(RenewalMilestone item) {
        return new RenewalMilestoneView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.isActive()),
                item.getEntityCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RenewalMilestoneView> toRenewalMilestoneViews(List<RenewalMilestone> items) {
        List<RenewalMilestoneView> views = new ArrayList<>();
        for (RenewalMilestone item : items) {
            views.add(toRenewalMilestoneView(item));
        }
        return views;
    }

    public static double sumRenewalMilestoneView(RenewalMilestoneView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return (double) parsedRetries + parsedThreshold + (double) parsedBookingDate;
    }
}
