package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class EliminationSegmentReports {
    private EliminationSegmentReports() {}

    public static EliminationSegmentReport buildEliminationSegmentReport(String title, List<EliminationSegment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (EliminationSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new EliminationSegmentReport(title, totals, counts, clock.now());
    }
}
