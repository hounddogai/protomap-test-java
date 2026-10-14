package com.acme.finance.leasing.rightofuse.usetier;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryRightOfUseTierReports {
    private PrimaryRightOfUseTierReports() {}

    public static PrimaryRightOfUseTierReport buildPrimaryRightOfUseTierReport(String title, List<PrimaryRightOfUseTier> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PrimaryRightOfUseTier item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PrimaryRightOfUseTierReport(title, totals, counts, clock.now());
    }
}
