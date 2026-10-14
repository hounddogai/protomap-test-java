package com.acme.finance.leasing.lease.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingLeaseOverrideViews {
    private PendingLeaseOverrideViews() {}

    public static PendingLeaseOverrideView toPendingLeaseOverrideView(PendingLeaseOverride item) {
        return new PendingLeaseOverrideView(
                item.getCode(),
                item.getTitle(),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingLeaseOverrideView> toPendingLeaseOverrideViews(List<PendingLeaseOverride> items) {
        List<PendingLeaseOverrideView> views = new ArrayList<>();
        for (PendingLeaseOverride item : items) {
            views.add(toPendingLeaseOverrideView(item));
        }
        return views;
    }

    public static double sumPendingLeaseOverrideView(PendingLeaseOverrideView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        return parsedThreshold;
    }
}
