package com.acme.finance.leasing.amortization.amortizationsummary;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedAmortizationOverrideReports {
    private WeightedAmortizationOverrideReports() {}

    public static WeightedAmortizationOverrideReport buildWeightedAmortizationOverrideReport(String title, List<WeightedAmortizationOverride> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WeightedAmortizationOverride item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WeightedAmortizationOverrideReport(title, totals, counts, clock.now());
    }
}
