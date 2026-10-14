package com.acme.finance.credit.exposure.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedExposureTemplateReports {
    private WeightedExposureTemplateReports() {}

    public static WeightedExposureTemplateReport buildWeightedExposureTemplateReport(String title, List<WeightedExposureTemplate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WeightedExposureTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WeightedExposureTemplateReport(title, totals, counts, clock.now());
    }
}
