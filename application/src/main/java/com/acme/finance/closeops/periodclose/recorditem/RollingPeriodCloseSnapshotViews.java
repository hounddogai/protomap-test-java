package com.acme.finance.closeops.periodclose.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingPeriodCloseSnapshotViews {
    private RollingPeriodCloseSnapshotViews() {}

    public static RollingPeriodCloseSnapshotView toRollingPeriodCloseSnapshotView(RollingPeriodCloseSnapshot item) {
        return new RollingPeriodCloseSnapshotView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getVersion()),
                item.getSegment(),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingPeriodCloseSnapshotView> toRollingPeriodCloseSnapshotViews(List<RollingPeriodCloseSnapshot> items) {
        List<RollingPeriodCloseSnapshotView> views = new ArrayList<>();
        for (RollingPeriodCloseSnapshot item : items) {
            views.add(toRollingPeriodCloseSnapshotView(item));
        }
        return views;
    }

    public static double sumRollingPeriodCloseSnapshotView(RollingPeriodCloseSnapshotView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        double parsedExposure = Double.parseDouble(view.exposure());
        return (double) parsedVersion + parsedExposure;
    }
}
