package com.acme.finance.leasing.rightofuse.snapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryRightOfUseSnapshotReports {
    private PrimaryRightOfUseSnapshotReports() {}

    public static PrimaryRightOfUseSnapshotReport buildPrimaryRightOfUseSnapshotReport(String title, List<PrimaryRightOfUseSnapshot> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PrimaryRightOfUseSnapshot item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PrimaryRightOfUseSnapshotReport(title, totals, counts, clock.now());
    }
}
