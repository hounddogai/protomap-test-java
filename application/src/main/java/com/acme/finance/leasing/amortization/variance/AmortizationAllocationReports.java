package com.acme.finance.leasing.amortization.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AmortizationAllocationReports {
    private AmortizationAllocationReports() {}

    public static AmortizationAllocationReport buildAmortizationAllocationReport(String title, List<AmortizationAllocation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AmortizationAllocation item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AmortizationAllocationReport(title, totals, counts, clock.now());
    }
}
