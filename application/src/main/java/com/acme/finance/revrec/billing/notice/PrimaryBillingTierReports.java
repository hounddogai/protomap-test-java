package com.acme.finance.revrec.billing.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryBillingTierReports {
    private PrimaryBillingTierReports() {}

    public static PrimaryBillingTierReport buildPrimaryBillingTierReport(String title, List<PrimaryBillingTier> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PrimaryBillingTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PrimaryBillingTierReport(title, totals, counts, clock.now());
    }
}
