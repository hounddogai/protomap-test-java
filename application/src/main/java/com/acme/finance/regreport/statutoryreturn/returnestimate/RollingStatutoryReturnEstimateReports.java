package com.acme.finance.regreport.statutoryreturn.returnestimate;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingStatutoryReturnEstimateReports {
    private RollingStatutoryReturnEstimateReports() {}

    public static RollingStatutoryReturnEstimateReport buildRollingStatutoryReturnEstimateReport(String title, List<RollingStatutoryReturnEstimate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RollingStatutoryReturnEstimate item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RollingStatutoryReturnEstimateReport(title, totals, counts, clock.now());
    }
}
