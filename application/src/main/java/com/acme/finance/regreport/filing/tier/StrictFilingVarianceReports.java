package com.acme.finance.regreport.filing.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictFilingVarianceReports {
    private StrictFilingVarianceReports() {}

    public static StrictFilingVarianceReport buildStrictFilingVarianceReport(String title, List<StrictFilingVariance> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictFilingVariance item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictFilingVarianceReport(title, totals, counts, clock.now());
    }
}
