package com.acme.finance.closeops.accrual.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveAccrualEntryReports {
    private AdaptiveAccrualEntryReports() {}

    public static AdaptiveAccrualEntryReport buildAdaptiveAccrualEntryReport(String title, List<AdaptiveAccrualEntry> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AdaptiveAccrualEntry item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AdaptiveAccrualEntryReport(title, totals, counts, clock.now());
    }
}
