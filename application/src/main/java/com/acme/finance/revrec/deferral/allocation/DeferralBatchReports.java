package com.acme.finance.revrec.deferral.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DeferralBatchReports {
    private DeferralBatchReports() {}

    public static DeferralBatchReport buildDeferralBatchReport(String title, List<DeferralBatch> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DeferralBatch item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DeferralBatchReport(title, totals, counts, clock.now());
    }
}
