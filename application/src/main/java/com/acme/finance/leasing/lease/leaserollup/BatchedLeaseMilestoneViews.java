package com.acme.finance.leasing.lease.leaserollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedLeaseMilestoneViews {
    private BatchedLeaseMilestoneViews() {}

    public static BatchedLeaseMilestoneView toBatchedLeaseMilestoneView(BatchedLeaseMilestone item) {
        return new BatchedLeaseMilestoneView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getCountry(),
                item.getLocale(),
                Integer.toString(item.getUpdatedAt()),
                item.getName(),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedLeaseMilestoneView> toBatchedLeaseMilestoneViews(List<BatchedLeaseMilestone> items) {
        List<BatchedLeaseMilestoneView> views = new ArrayList<>();
        for (BatchedLeaseMilestone item : items) {
            views.add(toBatchedLeaseMilestoneView(item));
        }
        return views;
    }

    public static double sumBatchedLeaseMilestoneView(BatchedLeaseMilestoneView view) {
        double parsedRate = Double.parseDouble(view.rate());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedVersion = Integer.parseInt(view.version());
        return parsedRate + (double) parsedUpdatedAt + (double) parsedVersion;
    }
}
