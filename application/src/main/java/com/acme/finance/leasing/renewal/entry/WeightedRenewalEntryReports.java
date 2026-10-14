package com.acme.finance.leasing.renewal.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedRenewalEntryReports {
    private WeightedRenewalEntryReports() {}

    public static WeightedRenewalEntryReport buildWeightedRenewalEntryReport(String title, List<WeightedRenewalEntry> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WeightedRenewalEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WeightedRenewalEntryReport(title, totals, counts, clock.now());
    }
}
