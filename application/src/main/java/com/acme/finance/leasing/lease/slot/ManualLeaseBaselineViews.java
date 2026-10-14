package com.acme.finance.leasing.lease.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualLeaseBaselineViews {
    private ManualLeaseBaselineViews() {}

    public static ManualLeaseBaselineView toManualLeaseBaselineView(ManualLeaseBaseline item) {
        return new ManualLeaseBaselineView(
                item.getCode(),
                item.getName(),
                item.getChannel(),
                item.getNotes(),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualLeaseBaselineView> toManualLeaseBaselineViews(List<ManualLeaseBaseline> items) {
        List<ManualLeaseBaselineView> views = new ArrayList<>();
        for (ManualLeaseBaseline item : items) {
            views.add(toManualLeaseBaselineView(item));
        }
        return views;
    }

    public static double sumManualLeaseBaselineView(ManualLeaseBaselineView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        return (double) parsedBatchSize;
    }
}
