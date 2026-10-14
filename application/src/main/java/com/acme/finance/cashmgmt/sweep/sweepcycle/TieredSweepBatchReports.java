package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredSweepBatchReports {
    private TieredSweepBatchReports() {}

    public static TieredSweepBatchReport buildTieredSweepBatchReport(String title, List<TieredSweepBatch> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredSweepBatch item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredSweepBatchReport(title, totals, counts, clock.now());
    }
}
