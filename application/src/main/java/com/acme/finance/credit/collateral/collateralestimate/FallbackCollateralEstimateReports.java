package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackCollateralEstimateReports {
    private FallbackCollateralEstimateReports() {}

    public static FallbackCollateralEstimateReport buildFallbackCollateralEstimateReport(String title, List<FallbackCollateralEstimate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FallbackCollateralEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FallbackCollateralEstimateReport(title, totals, counts, clock.now());
    }
}
