package com.acme.finance.spendctl.approvalchain.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ApprovalChainCheckpointReports {
    private ApprovalChainCheckpointReports() {}

    public static ApprovalChainCheckpointReport buildApprovalChainCheckpointReport(String title, List<ApprovalChainCheckpoint> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ApprovalChainCheckpoint item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ApprovalChainCheckpointReport(title, totals, counts, clock.now());
    }
}
