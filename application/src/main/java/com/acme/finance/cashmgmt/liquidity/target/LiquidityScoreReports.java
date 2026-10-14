package com.acme.finance.cashmgmt.liquidity.target;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityScoreReports {
    private LiquidityScoreReports() {}

    public static LiquidityScoreReport buildLiquidityScoreReport(String title, List<LiquidityScore> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LiquidityScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LiquidityScoreReport(title, totals, counts, clock.now());
    }
}
