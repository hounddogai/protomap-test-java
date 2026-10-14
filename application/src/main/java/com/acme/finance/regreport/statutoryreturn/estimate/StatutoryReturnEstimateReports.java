package com.acme.finance.regreport.statutoryreturn.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StatutoryReturnEstimateReports {
    private StatutoryReturnEstimateReports() {}

    public static StatutoryReturnEstimateReport buildStatutoryReturnEstimateReport(String title, List<StatutoryReturnEstimate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StatutoryReturnEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StatutoryReturnEstimateReport(title, totals, counts, clock.now());
    }
}
