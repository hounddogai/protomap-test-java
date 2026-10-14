package com.acme.finance.investor.distribution.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DistributionRecordReports {
    private DistributionRecordReports() {}

    public static DistributionRecordReport buildDistributionRecordReport(String title, List<DistributionRecord> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DistributionRecord item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DistributionRecordReport(title, totals, counts, clock.now());
    }
}
