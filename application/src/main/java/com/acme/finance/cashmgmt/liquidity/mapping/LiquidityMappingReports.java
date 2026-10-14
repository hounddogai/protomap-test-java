package com.acme.finance.cashmgmt.liquidity.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityMappingReports {
    private LiquidityMappingReports() {}

    public static LiquidityMappingReport buildLiquidityMappingReport(String title, List<LiquidityMapping> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LiquidityMapping item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LiquidityMappingReport(title, totals, counts, clock.now());
    }
}
