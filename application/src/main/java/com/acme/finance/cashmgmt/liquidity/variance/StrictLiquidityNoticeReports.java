package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictLiquidityNoticeReports {
    private StrictLiquidityNoticeReports() {}

    public static StrictLiquidityNoticeReport buildStrictLiquidityNoticeReport(String title, List<StrictLiquidityNotice> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictLiquidityNotice item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictLiquidityNoticeReport(title, totals, counts, clock.now());
    }
}
