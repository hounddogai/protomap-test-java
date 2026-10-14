package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalHeadcountPlanGroupReports {
    private RegionalHeadcountPlanGroupReports() {}

    public static RegionalHeadcountPlanGroupReport buildRegionalHeadcountPlanGroupReport(String title, List<RegionalHeadcountPlanGroup> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RegionalHeadcountPlanGroup item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RegionalHeadcountPlanGroupReport(title, totals, counts, clock.now());
    }
}
