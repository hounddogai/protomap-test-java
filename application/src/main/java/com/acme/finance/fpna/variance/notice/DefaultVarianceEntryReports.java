package com.acme.finance.fpna.variance.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultVarianceEntryReports {
    private DefaultVarianceEntryReports() {}

    public static DefaultVarianceEntryReport buildDefaultVarianceEntryReport(String title, List<DefaultVarianceEntry> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DefaultVarianceEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DefaultVarianceEntryReport(title, totals, counts, clock.now());
    }
}
