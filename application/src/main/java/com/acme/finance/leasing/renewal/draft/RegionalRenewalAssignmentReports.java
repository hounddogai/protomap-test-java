package com.acme.finance.leasing.renewal.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalRenewalAssignmentReports {
    private RegionalRenewalAssignmentReports() {}

    public static RegionalRenewalAssignmentReport buildRegionalRenewalAssignmentReport(String title, List<RegionalRenewalAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RegionalRenewalAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RegionalRenewalAssignmentReport(title, totals, counts, clock.now());
    }
}
