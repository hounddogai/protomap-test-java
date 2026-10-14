package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyPolicyBreachSummaryReports {
    private LegacyPolicyBreachSummaryReports() {}

    public static LegacyPolicyBreachSummaryReport buildLegacyPolicyBreachSummaryReport(String title, List<LegacyPolicyBreachSummary> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LegacyPolicyBreachSummary item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LegacyPolicyBreachSummaryReport(title, totals, counts, clock.now());
    }
}
