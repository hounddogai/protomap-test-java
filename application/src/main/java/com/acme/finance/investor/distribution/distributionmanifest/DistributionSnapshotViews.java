package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionSnapshotViews {
    private DistributionSnapshotViews() {}

    public static DistributionSnapshotView toDistributionSnapshotView(DistributionSnapshot item) {
        return new DistributionSnapshotView(
                item.getCode(),
                item.getTitle(),
                String.valueOf(item.isArchived()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionSnapshotView> toDistributionSnapshotViews(List<DistributionSnapshot> items) {
        List<DistributionSnapshotView> views = new ArrayList<>();
        for (DistributionSnapshot item : items) {
            views.add(toDistributionSnapshotView(item));
        }
        return views;
    }

    public static double sumDistributionSnapshotView(DistributionSnapshotView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedCapacity;
    }
}
