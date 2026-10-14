package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedHeadcountPlanManifestReports {
    private BatchedHeadcountPlanManifestReports() {}

    public static BatchedHeadcountPlanManifestReport buildBatchedHeadcountPlanManifestReport(String title, List<BatchedHeadcountPlanManifest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BatchedHeadcountPlanManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BatchedHeadcountPlanManifestReport(title, totals, counts, clock.now());
    }
}
