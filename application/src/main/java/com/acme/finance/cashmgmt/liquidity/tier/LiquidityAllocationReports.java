package com.acme.finance.cashmgmt.liquidity.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityAllocationReports {
    private LiquidityAllocationReports() {}

    public static LiquidityAllocationReport buildLiquidityAllocationReport(String title, List<LiquidityAllocation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LiquidityAllocation item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LiquidityAllocationReport(title, totals, counts, clock.now());
    }
}
