package com.acme.finance.credit.covenant.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CovenantRuleReports {
    private CovenantRuleReports() {}

    public static CovenantRuleReport buildCovenantRuleReport(String title, List<CovenantRule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CovenantRule item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CovenantRuleReport(title, totals, counts, clock.now());
    }
}
