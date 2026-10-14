package com.acme.finance.investor.nav.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NavEntryReports {
    private NavEntryReports() {}

    public static NavEntryReport buildNavEntryReport(String title, List<NavEntry> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (NavEntry item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new NavEntryReport(title, totals, counts, clock.now());
    }
}
