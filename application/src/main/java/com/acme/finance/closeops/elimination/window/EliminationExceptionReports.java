package com.acme.finance.closeops.elimination.window;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class EliminationExceptionReports {
    private EliminationExceptionReports() {}

    public static EliminationExceptionReport buildEliminationExceptionReport(String title, List<EliminationException> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (EliminationException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new EliminationExceptionReport(title, totals, counts, clock.now());
    }
}
