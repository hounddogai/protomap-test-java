package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class HeadcountPlanBatchReports {
    private HeadcountPlanBatchReports() {}

    public static HeadcountPlanBatchReport buildHeadcountPlanBatchReport(String title, List<HeadcountPlanBatch> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (HeadcountPlanBatch item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new HeadcountPlanBatchReport(title, totals, counts, clock.now());
    }
}
