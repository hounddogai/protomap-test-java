package com.acme.finance.credit.limitbreach.breachgroup;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredLimitBreachGroupReports {
    private TieredLimitBreachGroupReports() {}

    public static TieredLimitBreachGroupReport buildTieredLimitBreachGroupReport(String title, List<TieredLimitBreachGroup> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredLimitBreachGroup item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredLimitBreachGroupReport(title, totals, counts, clock.now());
    }
}
