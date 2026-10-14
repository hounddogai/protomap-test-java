package com.acme.finance.taxops.filing.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingBaselineReports {
    private FilingBaselineReports() {}

    public static FilingBaselineReport buildFilingBaselineReport(String title, List<FilingBaseline> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FilingBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FilingBaselineReport(title, totals, counts, clock.now());
    }
}
