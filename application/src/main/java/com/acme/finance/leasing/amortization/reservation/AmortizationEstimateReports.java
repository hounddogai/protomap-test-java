package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AmortizationEstimateReports {
    private AmortizationEstimateReports() {}

    public static AmortizationEstimateReport buildAmortizationEstimateReport(String title, List<AmortizationEstimate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AmortizationEstimate item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AmortizationEstimateReport(title, totals, counts, clock.now());
    }
}
