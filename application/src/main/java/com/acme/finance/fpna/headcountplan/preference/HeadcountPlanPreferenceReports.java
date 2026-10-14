package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class HeadcountPlanPreferenceReports {
    private HeadcountPlanPreferenceReports() {}

    public static HeadcountPlanPreferenceReport buildHeadcountPlanPreferenceReport(String title, List<HeadcountPlanPreference> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (HeadcountPlanPreference item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new HeadcountPlanPreferenceReport(title, totals, counts, clock.now());
    }
}
