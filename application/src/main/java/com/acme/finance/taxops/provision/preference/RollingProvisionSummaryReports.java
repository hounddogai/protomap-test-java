package com.acme.finance.taxops.provision.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingProvisionSummaryReports {
    private RollingProvisionSummaryReports() {}

    public static RollingProvisionSummaryReport buildRollingProvisionSummaryReport(String title, List<RollingProvisionSummary> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RollingProvisionSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RollingProvisionSummaryReport(title, totals, counts, clock.now());
    }
}
