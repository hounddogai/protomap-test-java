package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingForecastSlotReports {
    private PendingForecastSlotReports() {}

    public static PendingForecastSlotReport buildPendingForecastSlotReport(String title, List<PendingForecastSlot> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PendingForecastSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PendingForecastSlotReport(title, totals, counts, clock.now());
    }
}
