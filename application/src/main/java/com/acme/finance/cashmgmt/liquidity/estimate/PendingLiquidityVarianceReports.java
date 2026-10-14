package com.acme.finance.cashmgmt.liquidity.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingLiquidityVarianceReports {
    private PendingLiquidityVarianceReports() {}

    public static PendingLiquidityVarianceReport buildPendingLiquidityVarianceReport(String title, List<PendingLiquidityVariance> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PendingLiquidityVariance item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PendingLiquidityVarianceReport(title, totals, counts, clock.now());
    }
}
