package com.acme.finance.closeops.accrual.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveAccrualMilestoneViews {
    private AdaptiveAccrualMilestoneViews() {}

    public static AdaptiveAccrualMilestoneView toAdaptiveAccrualMilestoneView(AdaptiveAccrualMilestone item) {
        return new AdaptiveAccrualMilestoneView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveAccrualMilestoneView> toAdaptiveAccrualMilestoneViews(List<AdaptiveAccrualMilestone> items) {
        List<AdaptiveAccrualMilestoneView> views = new ArrayList<>();
        for (AdaptiveAccrualMilestone item : items) {
            views.add(toAdaptiveAccrualMilestoneView(item));
        }
        return views;
    }

    public static double sumAdaptiveAccrualMilestoneView(AdaptiveAccrualMilestoneView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return (double) parsedCapacity + (double) parsedBookingDate;
    }
}
