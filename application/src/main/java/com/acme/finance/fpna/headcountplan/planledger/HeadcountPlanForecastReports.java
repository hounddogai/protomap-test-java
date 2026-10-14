package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class HeadcountPlanForecastReports {
    private HeadcountPlanForecastReports() {}

    public static HeadcountPlanForecastReport buildHeadcountPlanForecastReport(String title, List<HeadcountPlanForecast> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (HeadcountPlanForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new HeadcountPlanForecastReport(title, totals, counts, clock.now());
    }
}
