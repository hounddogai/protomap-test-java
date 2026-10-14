package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepRuleReports {
    private SweepRuleReports() {}

    public static SweepRuleReport buildSweepRuleReport(String title, List<SweepRule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SweepRule item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SweepRuleReport(title, totals, counts, clock.now());
    }
}
