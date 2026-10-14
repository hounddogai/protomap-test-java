package com.acme.finance.cashmgmt.liquidity.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityAuditReports {
    private LiquidityAuditReports() {}

    public static LiquidityAuditReport buildLiquidityAuditReport(String title, List<LiquidityAudit> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LiquidityAudit item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LiquidityAuditReport(title, totals, counts, clock.now());
    }
}
