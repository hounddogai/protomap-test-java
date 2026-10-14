package com.acme.finance.cashmgmt.liquidity.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityTierReports {
    private LiquidityTierReports() {}

    public static LiquidityTierReport buildLiquidityTierReport(String title, List<LiquidityTier> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LiquidityTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LiquidityTierReport(title, totals, counts, clock.now());
    }
}
