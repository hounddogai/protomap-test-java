package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingRecordReports {
    private FilingRecordReports() {}

    public static FilingRecordReport buildFilingRecordReport(String title, List<FilingRecord> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FilingRecord item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FilingRecordReport(title, totals, counts, clock.now());
    }
}
