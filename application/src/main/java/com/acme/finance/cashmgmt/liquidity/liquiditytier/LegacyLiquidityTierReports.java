package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyLiquidityTierReports {
    private LegacyLiquidityTierReports() {}

    public static LegacyLiquidityTierReport buildLegacyLiquidityTierReport(String title, List<LegacyLiquidityTier> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LegacyLiquidityTier item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LegacyLiquidityTierReport(title, totals, counts, clock.now());
    }
}
