package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyStatutoryReturnEntryReports {
    private LegacyStatutoryReturnEntryReports() {}

    public static LegacyStatutoryReturnEntryReport buildLegacyStatutoryReturnEntryReport(String title, List<LegacyStatutoryReturnEntry> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LegacyStatutoryReturnEntry item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LegacyStatutoryReturnEntryReport(title, totals, counts, clock.now());
    }
}
