package com.acme.finance.leasing.renewal.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RenewalProfileReports {
    private RenewalProfileReports() {}

    public static RenewalProfileReport buildRenewalProfileReport(String title, List<RenewalProfile> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RenewalProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RenewalProfileReport(title, totals, counts, clock.now());
    }
}
