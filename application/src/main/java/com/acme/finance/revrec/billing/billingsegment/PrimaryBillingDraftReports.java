package com.acme.finance.revrec.billing.billingsegment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryBillingDraftReports {
    private PrimaryBillingDraftReports() {}

    public static PrimaryBillingDraftReport buildPrimaryBillingDraftReport(String title, List<PrimaryBillingDraft> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PrimaryBillingDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PrimaryBillingDraftReport(title, totals, counts, clock.now());
    }
}
