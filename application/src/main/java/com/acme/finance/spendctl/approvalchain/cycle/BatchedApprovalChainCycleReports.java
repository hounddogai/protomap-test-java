package com.acme.finance.spendctl.approvalchain.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedApprovalChainCycleReports {
    private BatchedApprovalChainCycleReports() {}

    public static BatchedApprovalChainCycleReport buildBatchedApprovalChainCycleReport(String title, List<BatchedApprovalChainCycle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BatchedApprovalChainCycle item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BatchedApprovalChainCycleReport(title, totals, counts, clock.now());
    }
}
