package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalLiquidityDraftReports {
    private SeasonalLiquidityDraftReports() {}

    public static SeasonalLiquidityDraftReport buildSeasonalLiquidityDraftReport(String title, List<SeasonalLiquidityDraft> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SeasonalLiquidityDraft item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SeasonalLiquidityDraftReport(title, totals, counts, clock.now());
    }
}
