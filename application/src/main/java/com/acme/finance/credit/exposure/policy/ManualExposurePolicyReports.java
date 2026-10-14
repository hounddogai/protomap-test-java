package com.acme.finance.credit.exposure.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualExposurePolicyReports {
    private ManualExposurePolicyReports() {}

    public static ManualExposurePolicyReport buildManualExposurePolicyReport(String title, List<ManualExposurePolicy> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ManualExposurePolicy item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ManualExposurePolicyReport(title, totals, counts, clock.now());
    }
}
