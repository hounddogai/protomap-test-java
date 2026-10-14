package com.acme.finance.credit.collateral.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CollateralSummaryReports {
    private CollateralSummaryReports() {}

    public static CollateralSummaryReport buildCollateralSummaryReport(String title, List<CollateralSummary> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CollateralSummary item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CollateralSummaryReport(title, totals, counts, clock.now());
    }
}
