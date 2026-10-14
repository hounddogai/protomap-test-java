package com.acme.finance.cashmgmt.liquidity.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquiditySegmentReports {
    private LiquiditySegmentReports() {}

    public static LiquiditySegmentReport buildLiquiditySegmentReport(String title, List<LiquiditySegment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LiquiditySegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LiquiditySegmentReport(title, totals, counts, clock.now());
    }
}
