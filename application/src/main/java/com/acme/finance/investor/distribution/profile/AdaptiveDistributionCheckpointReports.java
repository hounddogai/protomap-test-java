package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveDistributionCheckpointReports {
    private AdaptiveDistributionCheckpointReports() {}

    public static AdaptiveDistributionCheckpointReport buildAdaptiveDistributionCheckpointReport(String title, List<AdaptiveDistributionCheckpoint> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AdaptiveDistributionCheckpoint item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AdaptiveDistributionCheckpointReport(title, totals, counts, clock.now());
    }
}
