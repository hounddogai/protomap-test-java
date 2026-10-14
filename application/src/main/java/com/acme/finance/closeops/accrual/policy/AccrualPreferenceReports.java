package com.acme.finance.closeops.accrual.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AccrualPreferenceReports {
    private AccrualPreferenceReports() {}

    public static AccrualPreferenceReport buildAccrualPreferenceReport(String title, List<AccrualPreference> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AccrualPreference item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AccrualPreferenceReport(title, totals, counts, clock.now());
    }
}
