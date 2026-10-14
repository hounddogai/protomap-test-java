package com.acme.finance.fpna.scenario.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyScenarioRequestReports {
    private LegacyScenarioRequestReports() {}

    public static LegacyScenarioRequestReport buildLegacyScenarioRequestReport(String title, List<LegacyScenarioRequest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LegacyScenarioRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LegacyScenarioRequestReport(title, totals, counts, clock.now());
    }
}
