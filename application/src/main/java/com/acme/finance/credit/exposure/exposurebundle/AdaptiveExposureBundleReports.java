package com.acme.finance.credit.exposure.exposurebundle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveExposureBundleReports {
    private AdaptiveExposureBundleReports() {}

    public static AdaptiveExposureBundleReport buildAdaptiveExposureBundleReport(String title, List<AdaptiveExposureBundle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AdaptiveExposureBundle item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AdaptiveExposureBundleReport(title, totals, counts, clock.now());
    }
}
