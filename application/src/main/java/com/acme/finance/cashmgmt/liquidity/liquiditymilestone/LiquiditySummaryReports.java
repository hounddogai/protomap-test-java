package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquiditySummaryReports {
    private LiquiditySummaryReports() {}

    public static LiquiditySummaryReport buildLiquiditySummaryReport(String title, List<LiquiditySummary> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LiquiditySummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LiquiditySummaryReport(title, totals, counts, clock.now());
    }
}
