package com.acme.finance.taxops.nexus.score;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NexusScoreReports {
    private NexusScoreReports() {}

    public static NexusScoreReport buildNexusScoreReport(String title, List<NexusScore> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (NexusScore item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new NexusScoreReport(title, totals, counts, clock.now());
    }
}
