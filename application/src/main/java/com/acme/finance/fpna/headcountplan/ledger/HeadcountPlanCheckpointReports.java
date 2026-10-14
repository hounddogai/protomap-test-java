package com.acme.finance.fpna.headcountplan.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class HeadcountPlanCheckpointReports {
    private HeadcountPlanCheckpointReports() {}

    public static HeadcountPlanCheckpointReport buildHeadcountPlanCheckpointReport(String title, List<HeadcountPlanCheckpoint> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (HeadcountPlanCheckpoint item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new HeadcountPlanCheckpointReport(title, totals, counts, clock.now());
    }
}
