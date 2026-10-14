package com.acme.finance.spendctl.approvalchain.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ApprovalChainProfileReports {
    private ApprovalChainProfileReports() {}

    public static ApprovalChainProfileReport buildApprovalChainProfileReport(String title, List<ApprovalChainProfile> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ApprovalChainProfile item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ApprovalChainProfileReport(title, totals, counts, clock.now());
    }
}
