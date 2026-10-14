package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScenarioDraftReports {
    private ScenarioDraftReports() {}

    public static ScenarioDraftReport buildScenarioDraftReport(String title, List<ScenarioDraft> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScenarioDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScenarioDraftReport(title, totals, counts, clock.now());
    }
}
