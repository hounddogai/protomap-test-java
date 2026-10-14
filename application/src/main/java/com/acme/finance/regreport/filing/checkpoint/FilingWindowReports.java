package com.acme.finance.regreport.filing.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingWindowReports {
    private FilingWindowReports() {}

    public static FilingWindowReport buildFilingWindowReport(String title, List<FilingWindow> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FilingWindow item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FilingWindowReport(title, totals, counts, clock.now());
    }
}
