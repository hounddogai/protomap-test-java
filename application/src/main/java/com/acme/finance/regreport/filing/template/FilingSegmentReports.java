package com.acme.finance.regreport.filing.template;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingSegmentReports {
    private FilingSegmentReports() {}

    public static FilingSegmentReport buildFilingSegmentReport(String title, List<FilingSegment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FilingSegment item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FilingSegmentReport(title, totals, counts, clock.now());
    }
}
