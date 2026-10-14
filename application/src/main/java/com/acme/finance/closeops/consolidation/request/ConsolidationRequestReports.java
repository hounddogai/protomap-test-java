package com.acme.finance.closeops.consolidation.request;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ConsolidationRequestReports {
    private ConsolidationRequestReports() {}

    public static ConsolidationRequestReport buildConsolidationRequestReport(String title, List<ConsolidationRequest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ConsolidationRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ConsolidationRequestReport(title, totals, counts, clock.now());
    }
}
