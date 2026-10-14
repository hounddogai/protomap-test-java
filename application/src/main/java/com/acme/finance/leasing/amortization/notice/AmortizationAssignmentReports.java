package com.acme.finance.leasing.amortization.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AmortizationAssignmentReports {
    private AmortizationAssignmentReports() {}

    public static AmortizationAssignmentReport buildAmortizationAssignmentReport(String title, List<AmortizationAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AmortizationAssignment item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AmortizationAssignmentReport(title, totals, counts, clock.now());
    }
}
