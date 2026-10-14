package com.acme.finance.fpna.variance.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualVarianceBudgetReports {
    private ManualVarianceBudgetReports() {}

    public static ManualVarianceBudgetReport buildManualVarianceBudgetReport(String title, List<ManualVarianceBudget> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ManualVarianceBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ManualVarianceBudgetReport(title, totals, counts, clock.now());
    }
}
