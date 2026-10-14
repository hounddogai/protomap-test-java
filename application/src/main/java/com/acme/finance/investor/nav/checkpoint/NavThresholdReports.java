package com.acme.finance.investor.nav.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NavThresholdReports {
    private NavThresholdReports() {}

    public static NavThresholdReport buildNavThresholdReport(String title, List<NavThreshold> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (NavThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new NavThresholdReport(title, totals, counts, clock.now());
    }
}
