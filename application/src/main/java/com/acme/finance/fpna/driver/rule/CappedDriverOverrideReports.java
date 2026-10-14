package com.acme.finance.fpna.driver.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedDriverOverrideReports {
    private CappedDriverOverrideReports() {}

    public static CappedDriverOverrideReport buildCappedDriverOverrideReport(String title, List<CappedDriverOverride> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CappedDriverOverride item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CappedDriverOverrideReport(title, totals, counts, clock.now());
    }
}
