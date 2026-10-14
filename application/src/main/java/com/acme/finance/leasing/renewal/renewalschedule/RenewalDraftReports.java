package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RenewalDraftReports {
    private RenewalDraftReports() {}

    public static RenewalDraftReport buildRenewalDraftReport(String title, List<RenewalDraft> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RenewalDraft item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RenewalDraftReport(title, totals, counts, clock.now());
    }
}
