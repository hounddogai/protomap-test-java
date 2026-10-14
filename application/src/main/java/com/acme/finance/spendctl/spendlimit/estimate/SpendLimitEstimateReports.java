package com.acme.finance.spendctl.spendlimit.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SpendLimitEstimateReports {
    private SpendLimitEstimateReports() {}

    public static SpendLimitEstimateReport buildSpendLimitEstimateReport(String title, List<SpendLimitEstimate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SpendLimitEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SpendLimitEstimateReport(title, totals, counts, clock.now());
    }
}
