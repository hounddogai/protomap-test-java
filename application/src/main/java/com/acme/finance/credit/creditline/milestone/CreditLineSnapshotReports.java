package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CreditLineSnapshotReports {
    private CreditLineSnapshotReports() {}

    public static CreditLineSnapshotReport buildCreditLineSnapshotReport(String title, List<CreditLineSnapshot> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CreditLineSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CreditLineSnapshotReport(title, totals, counts, clock.now());
    }
}
