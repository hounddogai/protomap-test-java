package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingDriverRuleReports {
    private PendingDriverRuleReports() {}

    public static PendingDriverRuleReport buildPendingDriverRuleReport(String title, List<PendingDriverRule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PendingDriverRule item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PendingDriverRuleReport(title, totals, counts, clock.now());
    }
}
