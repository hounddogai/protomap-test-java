package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimarySweepPolicyReports {
    private PrimarySweepPolicyReports() {}

    public static PrimarySweepPolicyReport buildPrimarySweepPolicyReport(String title, List<PrimarySweepPolicy> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PrimarySweepPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PrimarySweepPolicyReport(title, totals, counts, clock.now());
    }
}
