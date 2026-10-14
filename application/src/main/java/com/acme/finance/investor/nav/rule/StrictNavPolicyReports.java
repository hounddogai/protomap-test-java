package com.acme.finance.investor.nav.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictNavPolicyReports {
    private StrictNavPolicyReports() {}

    public static StrictNavPolicyReport buildStrictNavPolicyReport(String title, List<StrictNavPolicy> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictNavPolicy item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictNavPolicyReport(title, totals, counts, clock.now());
    }
}
