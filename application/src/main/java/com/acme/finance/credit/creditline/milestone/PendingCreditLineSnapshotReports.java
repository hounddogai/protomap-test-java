package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingCreditLineSnapshotReports {
    private PendingCreditLineSnapshotReports() {}

    public static PendingCreditLineSnapshotReport buildPendingCreditLineSnapshotReport(String title, List<PendingCreditLineSnapshot> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PendingCreditLineSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PendingCreditLineSnapshotReport(title, totals, counts, clock.now());
    }
}
