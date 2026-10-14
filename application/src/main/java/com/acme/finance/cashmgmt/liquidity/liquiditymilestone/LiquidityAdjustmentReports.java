package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityAdjustmentReports {
    private LiquidityAdjustmentReports() {}

    public static LiquidityAdjustmentReport buildLiquidityAdjustmentReport(String title, List<LiquidityAdjustment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LiquidityAdjustment item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LiquidityAdjustmentReport(title, totals, counts, clock.now());
    }
}
