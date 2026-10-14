package com.acme.finance.taxops.withholding.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WithholdingBatchReports {
    private WithholdingBatchReports() {}

    public static WithholdingBatchReport buildWithholdingBatchReport(String title, List<WithholdingBatch> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WithholdingBatch item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WithholdingBatchReport(title, totals, counts, clock.now());
    }
}
