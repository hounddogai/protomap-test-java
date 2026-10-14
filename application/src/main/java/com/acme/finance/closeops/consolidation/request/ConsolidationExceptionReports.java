package com.acme.finance.closeops.consolidation.request;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ConsolidationExceptionReports {
    private ConsolidationExceptionReports() {}

    public static ConsolidationExceptionReport buildConsolidationExceptionReport(String title, List<ConsolidationException> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ConsolidationException item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ConsolidationExceptionReport(title, totals, counts, clock.now());
    }
}
