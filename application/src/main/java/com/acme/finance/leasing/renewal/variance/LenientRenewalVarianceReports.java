package com.acme.finance.leasing.renewal.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientRenewalVarianceReports {
    private LenientRenewalVarianceReports() {}

    public static LenientRenewalVarianceReport buildLenientRenewalVarianceReport(String title, List<LenientRenewalVariance> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LenientRenewalVariance item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LenientRenewalVarianceReport(title, totals, counts, clock.now());
    }
}
