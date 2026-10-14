package com.acme.finance.regreport.statutoryreturn.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StatutoryReturnEntryReports {
    private StatutoryReturnEntryReports() {}

    public static StatutoryReturnEntryReport buildStatutoryReturnEntryReport(String title, List<StatutoryReturnEntry> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StatutoryReturnEntry item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StatutoryReturnEntryReport(title, totals, counts, clock.now());
    }
}
