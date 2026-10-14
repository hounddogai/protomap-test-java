package com.acme.finance.credit.collateral.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CollateralProfileReports {
    private CollateralProfileReports() {}

    public static CollateralProfileReport buildCollateralProfileReport(String title, List<CollateralProfile> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CollateralProfile item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CollateralProfileReport(title, totals, counts, clock.now());
    }
}
