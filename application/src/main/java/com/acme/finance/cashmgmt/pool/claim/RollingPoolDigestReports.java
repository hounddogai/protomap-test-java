package com.acme.finance.cashmgmt.pool.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingPoolDigestReports {
    private RollingPoolDigestReports() {}

    public static RollingPoolDigestReport buildRollingPoolDigestReport(String title, List<RollingPoolDigest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RollingPoolDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RollingPoolDigestReport(title, totals, counts, clock.now());
    }
}
