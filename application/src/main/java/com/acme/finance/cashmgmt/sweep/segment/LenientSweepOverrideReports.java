package com.acme.finance.cashmgmt.sweep.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientSweepOverrideReports {
    private LenientSweepOverrideReports() {}

    public static LenientSweepOverrideReport buildLenientSweepOverrideReport(String title, List<LenientSweepOverride> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LenientSweepOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LenientSweepOverrideReport(title, totals, counts, clock.now());
    }
}
