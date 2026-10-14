package com.acme.finance.closeops.elimination.eliminationpolicy;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackEliminationExceptionReports {
    private FallbackEliminationExceptionReports() {}

    public static FallbackEliminationExceptionReport buildFallbackEliminationExceptionReport(String title, List<FallbackEliminationException> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FallbackEliminationException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FallbackEliminationExceptionReport(title, totals, counts, clock.now());
    }
}
