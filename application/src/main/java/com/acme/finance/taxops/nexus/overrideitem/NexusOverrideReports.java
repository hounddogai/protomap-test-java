package com.acme.finance.taxops.nexus.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NexusOverrideReports {
    private NexusOverrideReports() {}

    public static NexusOverrideReport buildNexusOverrideReport(String title, List<NexusOverride> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (NexusOverride item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new NexusOverrideReport(title, totals, counts, clock.now());
    }
}
