package com.acme.finance.credit.limitbreach.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyLimitBreachSlotReports {
    private LegacyLimitBreachSlotReports() {}

    public static LegacyLimitBreachSlotReport buildLegacyLimitBreachSlotReport(String title, List<LegacyLimitBreachSlot> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LegacyLimitBreachSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LegacyLimitBreachSlotReport(title, totals, counts, clock.now());
    }
}
