package com.acme.finance.cashmgmt.cashposition.template;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CashPositionAssignmentReports {
    private CashPositionAssignmentReports() {}

    public static CashPositionAssignmentReport buildCashPositionAssignmentReport(String title, List<CashPositionAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CashPositionAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CashPositionAssignmentReport(title, totals, counts, clock.now());
    }
}
