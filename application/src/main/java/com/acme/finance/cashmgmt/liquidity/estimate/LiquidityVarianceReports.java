package com.acme.finance.cashmgmt.liquidity.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityVarianceReports {
    private LiquidityVarianceReports() {}

    public static LiquidityVarianceReport buildLiquidityVarianceReport(String title, List<LiquidityVariance> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LiquidityVariance item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LiquidityVarianceReport(title, totals, counts, clock.now());
    }
}
