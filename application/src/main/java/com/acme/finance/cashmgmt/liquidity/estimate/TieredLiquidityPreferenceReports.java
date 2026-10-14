package com.acme.finance.cashmgmt.liquidity.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredLiquidityPreferenceReports {
    private TieredLiquidityPreferenceReports() {}

    public static TieredLiquidityPreferenceReport buildTieredLiquidityPreferenceReport(String title, List<TieredLiquidityPreference> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredLiquidityPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredLiquidityPreferenceReport(title, totals, counts, clock.now());
    }
}
