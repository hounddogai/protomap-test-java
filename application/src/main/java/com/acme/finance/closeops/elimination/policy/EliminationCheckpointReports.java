package com.acme.finance.closeops.elimination.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class EliminationCheckpointReports {
    private EliminationCheckpointReports() {}

    public static EliminationCheckpointReport buildEliminationCheckpointReport(String title, List<EliminationCheckpoint> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (EliminationCheckpoint item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new EliminationCheckpointReport(title, totals, counts, clock.now());
    }
}
