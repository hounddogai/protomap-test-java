package com.acme.finance.fpna.headcountplan.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveHeadcountPlanCheckpointReports {
    private AdaptiveHeadcountPlanCheckpointReports() {}

    public static AdaptiveHeadcountPlanCheckpointReport buildAdaptiveHeadcountPlanCheckpointReport(String title, List<AdaptiveHeadcountPlanCheckpoint> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AdaptiveHeadcountPlanCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AdaptiveHeadcountPlanCheckpointReport(title, totals, counts, clock.now());
    }
}
