package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualNexusWindowReports {
    private ManualNexusWindowReports() {}

    public static ManualNexusWindowReport buildManualNexusWindowReport(String title, List<ManualNexusWindow> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ManualNexusWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ManualNexusWindowReport(title, totals, counts, clock.now());
    }
}
