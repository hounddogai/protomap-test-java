package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalLeaseThresholdReports {
    private SeasonalLeaseThresholdReports() {}

    public static SeasonalLeaseThresholdReport buildSeasonalLeaseThresholdReport(String title, List<SeasonalLeaseThreshold> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SeasonalLeaseThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SeasonalLeaseThresholdReport(title, totals, counts, clock.now());
    }
}
