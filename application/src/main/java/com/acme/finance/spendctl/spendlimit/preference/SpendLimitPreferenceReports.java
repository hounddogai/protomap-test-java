package com.acme.finance.spendctl.spendlimit.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SpendLimitPreferenceReports {
    private SpendLimitPreferenceReports() {}

    public static SpendLimitPreferenceReport buildSpendLimitPreferenceReport(String title, List<SpendLimitPreference> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SpendLimitPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SpendLimitPreferenceReport(title, totals, counts, clock.now());
    }
}
