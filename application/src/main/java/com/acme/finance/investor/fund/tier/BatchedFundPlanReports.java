package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedFundPlanReports {
    private BatchedFundPlanReports() {}

    public static BatchedFundPlanReport buildBatchedFundPlanReport(String title, List<BatchedFundPlan> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BatchedFundPlan item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BatchedFundPlanReport(title, totals, counts, clock.now());
    }
}
