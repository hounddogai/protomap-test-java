package com.acme.finance.cashmgmt.liquidity.request;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityRequestReports {
    private LiquidityRequestReports() {}

    public static LiquidityRequestReport buildLiquidityRequestReport(String title, List<LiquidityRequest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LiquidityRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LiquidityRequestReport(title, totals, counts, clock.now());
    }
}
