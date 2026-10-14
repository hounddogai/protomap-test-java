package com.acme.finance.credit.creditline.score;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyCreditLineAssignmentReports {
    private LegacyCreditLineAssignmentReports() {}

    public static LegacyCreditLineAssignmentReport buildLegacyCreditLineAssignmentReport(String title, List<LegacyCreditLineAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LegacyCreditLineAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LegacyCreditLineAssignmentReport(title, totals, counts, clock.now());
    }
}
