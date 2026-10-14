package com.acme.finance.credit.collateral.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CollateralBundleReports {
    private CollateralBundleReports() {}

    public static CollateralBundleReport buildCollateralBundleReport(String title, List<CollateralBundle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CollateralBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CollateralBundleReport(title, totals, counts, clock.now());
    }
}
