package com.acme.finance.credit.limitbreach.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LimitBreachBatchReports {
    private LimitBreachBatchReports() {}

    public static LimitBreachBatchReport buildLimitBreachBatchReport(String title, List<LimitBreachBatch> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LimitBreachBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LimitBreachBatchReport(title, totals, counts, clock.now());
    }
}
