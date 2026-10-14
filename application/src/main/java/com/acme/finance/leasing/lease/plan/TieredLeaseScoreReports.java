package com.acme.finance.leasing.lease.plan;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredLeaseScoreReports {
    private TieredLeaseScoreReports() {}

    public static TieredLeaseScoreReport buildTieredLeaseScoreReport(String title, List<TieredLeaseScore> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredLeaseScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredLeaseScoreReport(title, totals, counts, clock.now());
    }
}
