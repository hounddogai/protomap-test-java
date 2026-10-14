package com.acme.finance.regreport.filing.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingRollupReports {
    private FilingRollupReports() {}

    public static FilingRollupReport buildFilingRollupReport(String title, List<FilingRollup> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FilingRollup item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FilingRollupReport(title, totals, counts, clock.now());
    }
}
