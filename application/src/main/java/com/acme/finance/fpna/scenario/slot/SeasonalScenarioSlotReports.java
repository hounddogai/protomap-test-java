package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalScenarioSlotReports {
    private SeasonalScenarioSlotReports() {}

    public static SeasonalScenarioSlotReport buildSeasonalScenarioSlotReport(String title, List<SeasonalScenarioSlot> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SeasonalScenarioSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SeasonalScenarioSlotReport(title, totals, counts, clock.now());
    }
}
