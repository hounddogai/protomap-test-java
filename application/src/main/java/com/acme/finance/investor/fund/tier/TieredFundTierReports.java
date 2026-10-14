package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredFundTierReports {
    private TieredFundTierReports() {}

    public static TieredFundTierReport buildTieredFundTierReport(String title, List<TieredFundTier> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredFundTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredFundTierReport(title, totals, counts, clock.now());
    }
}
