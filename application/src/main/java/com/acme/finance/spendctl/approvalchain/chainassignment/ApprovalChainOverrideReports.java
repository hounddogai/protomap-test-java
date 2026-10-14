package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ApprovalChainOverrideReports {
    private ApprovalChainOverrideReports() {}

    public static ApprovalChainOverrideReport buildApprovalChainOverrideReport(String title, List<ApprovalChainOverride> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ApprovalChainOverride item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ApprovalChainOverrideReport(title, totals, counts, clock.now());
    }
}
