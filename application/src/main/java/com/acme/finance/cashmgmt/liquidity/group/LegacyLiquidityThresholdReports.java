package com.acme.finance.cashmgmt.liquidity.group;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyLiquidityThresholdReports {
    private LegacyLiquidityThresholdReports() {}

    public static LegacyLiquidityThresholdReport buildLegacyLiquidityThresholdReport(String title, List<LegacyLiquidityThreshold> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LegacyLiquidityThreshold item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LegacyLiquidityThresholdReport(title, totals, counts, clock.now());
    }
}
