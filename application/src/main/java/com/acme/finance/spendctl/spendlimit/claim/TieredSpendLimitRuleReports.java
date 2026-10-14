package com.acme.finance.spendctl.spendlimit.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredSpendLimitRuleReports {
    private TieredSpendLimitRuleReports() {}

    public static TieredSpendLimitRuleReport buildTieredSpendLimitRuleReport(String title, List<TieredSpendLimitRule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredSpendLimitRule item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredSpendLimitRuleReport(title, totals, counts, clock.now());
    }
}
