package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class HeadcountPlanThresholdReports {
    private HeadcountPlanThresholdReports() {}

    public static HeadcountPlanThresholdReport buildHeadcountPlanThresholdReport(String title, List<HeadcountPlanThreshold> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (HeadcountPlanThreshold item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new HeadcountPlanThresholdReport(title, totals, counts, clock.now());
    }
}
