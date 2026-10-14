package com.acme.finance.closeops.journal.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalJournalPolicyReports {
    private RegionalJournalPolicyReports() {}

    public static RegionalJournalPolicyReport buildRegionalJournalPolicyReport(String title, List<RegionalJournalPolicy> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RegionalJournalPolicy item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RegionalJournalPolicyReport(title, totals, counts, clock.now());
    }
}
