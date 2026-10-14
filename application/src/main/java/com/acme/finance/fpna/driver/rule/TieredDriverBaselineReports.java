package com.acme.finance.fpna.driver.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredDriverBaselineReports {
    private TieredDriverBaselineReports() {}

    public static TieredDriverBaselineReport buildTieredDriverBaselineReport(String title, List<TieredDriverBaseline> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredDriverBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredDriverBaselineReport(title, totals, counts, clock.now());
    }
}
