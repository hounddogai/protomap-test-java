package com.acme.finance.credit.creditline.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedCreditLineManifestReports {
    private WeightedCreditLineManifestReports() {}

    public static WeightedCreditLineManifestReport buildWeightedCreditLineManifestReport(String title, List<WeightedCreditLineManifest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WeightedCreditLineManifest item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WeightedCreditLineManifestReport(title, totals, counts, clock.now());
    }
}
