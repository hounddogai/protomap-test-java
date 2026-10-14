package com.acme.finance.regreport.filing.score;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingEstimateReports {
    private FilingEstimateReports() {}

    public static FilingEstimateReport buildFilingEstimateReport(String title, List<FilingEstimate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FilingEstimate item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FilingEstimateReport(title, totals, counts, clock.now());
    }
}
