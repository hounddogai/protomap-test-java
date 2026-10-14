package com.acme.finance.revrec.billing.billingsnapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedBillingGroupReports {
    private BatchedBillingGroupReports() {}

    public static BatchedBillingGroupReport buildBatchedBillingGroupReport(String title, List<BatchedBillingGroup> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BatchedBillingGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BatchedBillingGroupReport(title, totals, counts, clock.now());
    }
}
