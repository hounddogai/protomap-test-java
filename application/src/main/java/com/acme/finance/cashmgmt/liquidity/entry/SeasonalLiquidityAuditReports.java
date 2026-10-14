package com.acme.finance.cashmgmt.liquidity.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalLiquidityAuditReports {
    private SeasonalLiquidityAuditReports() {}

    public static SeasonalLiquidityAuditReport buildSeasonalLiquidityAuditReport(String title, List<SeasonalLiquidityAudit> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SeasonalLiquidityAudit item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SeasonalLiquidityAuditReport(title, totals, counts, clock.now());
    }
}
