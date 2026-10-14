package com.acme.finance.cashmgmt.liquidity.target;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityTargetReports {
    private LiquidityTargetReports() {}

    public static LiquidityTargetReport buildLiquidityTargetReport(String title, List<LiquidityTarget> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LiquidityTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LiquidityTargetReport(title, totals, counts, clock.now());
    }
}
