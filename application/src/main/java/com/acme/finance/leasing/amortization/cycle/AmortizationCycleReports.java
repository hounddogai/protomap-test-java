package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AmortizationCycleReports {
    private AmortizationCycleReports() {}

    public static AmortizationCycleReport buildAmortizationCycleReport(String title, List<AmortizationCycle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AmortizationCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AmortizationCycleReport(title, totals, counts, clock.now());
    }
}
