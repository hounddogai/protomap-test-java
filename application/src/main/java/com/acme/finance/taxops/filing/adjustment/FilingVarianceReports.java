package com.acme.finance.taxops.filing.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingVarianceReports {
    private FilingVarianceReports() {}

    public static FilingVarianceReport buildFilingVarianceReport(String title, List<FilingVariance> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FilingVariance item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FilingVarianceReport(title, totals, counts, clock.now());
    }
}
