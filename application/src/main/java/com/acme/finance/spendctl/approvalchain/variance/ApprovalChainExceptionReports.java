package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ApprovalChainExceptionReports {
    private ApprovalChainExceptionReports() {}

    public static ApprovalChainExceptionReport buildApprovalChainExceptionReport(String title, List<ApprovalChainException> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ApprovalChainException item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ApprovalChainExceptionReport(title, totals, counts, clock.now());
    }
}
