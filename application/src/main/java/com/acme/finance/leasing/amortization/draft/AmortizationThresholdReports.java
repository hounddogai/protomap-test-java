package com.acme.finance.leasing.amortization.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AmortizationThresholdReports {
    private AmortizationThresholdReports() {}

    public static AmortizationThresholdReport buildAmortizationThresholdReport(String title, List<AmortizationThreshold> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AmortizationThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AmortizationThresholdReport(title, totals, counts, clock.now());
    }
}
