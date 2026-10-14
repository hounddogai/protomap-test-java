package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class HeadcountPlanOverrideReports {
    private HeadcountPlanOverrideReports() {}

    public static HeadcountPlanOverrideReport buildHeadcountPlanOverrideReport(String title, List<HeadcountPlanOverride> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (HeadcountPlanOverride item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new HeadcountPlanOverrideReport(title, totals, counts, clock.now());
    }
}
