package com.acme.finance.credit.collateral.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryCollateralMetricReports {
    private PrimaryCollateralMetricReports() {}

    public static PrimaryCollateralMetricReport buildPrimaryCollateralMetricReport(String title, List<PrimaryCollateralMetric> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PrimaryCollateralMetric item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PrimaryCollateralMetricReport(title, totals, counts, clock.now());
    }
}
