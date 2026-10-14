package com.acme.finance.leasing.amortization.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredAmortizationSnapshotReports {
    private TieredAmortizationSnapshotReports() {}

    public static TieredAmortizationSnapshotReport buildTieredAmortizationSnapshotReport(String title, List<TieredAmortizationSnapshot> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredAmortizationSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredAmortizationSnapshotReport(title, totals, counts, clock.now());
    }
}
