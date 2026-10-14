package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CollateralSlotReports {
    private CollateralSlotReports() {}

    public static CollateralSlotReport buildCollateralSlotReport(String title, List<CollateralSlot> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CollateralSlot item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CollateralSlotReport(title, totals, counts, clock.now());
    }
}
