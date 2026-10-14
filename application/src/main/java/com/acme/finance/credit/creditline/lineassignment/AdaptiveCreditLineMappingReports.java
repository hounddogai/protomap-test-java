package com.acme.finance.credit.creditline.lineassignment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveCreditLineMappingReports {
    private AdaptiveCreditLineMappingReports() {}

    public static AdaptiveCreditLineMappingReport buildAdaptiveCreditLineMappingReport(String title, List<AdaptiveCreditLineMapping> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AdaptiveCreditLineMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AdaptiveCreditLineMappingReport(title, totals, counts, clock.now());
    }
}
