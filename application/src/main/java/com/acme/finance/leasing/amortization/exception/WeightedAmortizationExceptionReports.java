package com.acme.finance.leasing.amortization.exception;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedAmortizationExceptionReports {
    private WeightedAmortizationExceptionReports() {}

    public static WeightedAmortizationExceptionReport buildWeightedAmortizationExceptionReport(String title, List<WeightedAmortizationException> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WeightedAmortizationException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WeightedAmortizationExceptionReport(title, totals, counts, clock.now());
    }
}
