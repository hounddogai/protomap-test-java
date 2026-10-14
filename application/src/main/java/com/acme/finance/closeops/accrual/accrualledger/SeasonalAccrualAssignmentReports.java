package com.acme.finance.closeops.accrual.accrualledger;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalAccrualAssignmentReports {
    private SeasonalAccrualAssignmentReports() {}

    public static SeasonalAccrualAssignmentReport buildSeasonalAccrualAssignmentReport(String title, List<SeasonalAccrualAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SeasonalAccrualAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SeasonalAccrualAssignmentReport(title, totals, counts, clock.now());
    }
}
