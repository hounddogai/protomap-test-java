package com.acme.finance.leasing.amortization.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AmortizationClaimReports {
    private AmortizationClaimReports() {}

    public static AmortizationClaimReport buildAmortizationClaimReport(String title, List<AmortizationClaim> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AmortizationClaim item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AmortizationClaimReport(title, totals, counts, clock.now());
    }
}
