package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveEliminationCheckpointReports {
    private AdaptiveEliminationCheckpointReports() {}

    public static AdaptiveEliminationCheckpointReport buildAdaptiveEliminationCheckpointReport(String title, List<AdaptiveEliminationCheckpoint> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AdaptiveEliminationCheckpoint item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AdaptiveEliminationCheckpointReport(title, totals, counts, clock.now());
    }
}
