package com.acme.finance.credit.limitbreach.breachsnapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualLimitBreachSnapshotViews {
    private ManualLimitBreachSnapshotViews() {}

    public static ManualLimitBreachSnapshotView toManualLimitBreachSnapshotView(ManualLimitBreachSnapshot item) {
        return new ManualLimitBreachSnapshotView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.isActive()),
                item.getChecksum(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualLimitBreachSnapshotView> toManualLimitBreachSnapshotViews(List<ManualLimitBreachSnapshot> items) {
        List<ManualLimitBreachSnapshotView> views = new ArrayList<>();
        for (ManualLimitBreachSnapshot item : items) {
            views.add(toManualLimitBreachSnapshotView(item));
        }
        return views;
    }

    public static double sumManualLimitBreachSnapshotView(ManualLimitBreachSnapshotView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        return (double) parsedTenorDays + parsedApprovalLimit;
    }
}
