package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ApprovalChainRecordReports {
    private ApprovalChainRecordReports() {}

    public static ApprovalChainRecordReport buildApprovalChainRecordReport(String title, List<ApprovalChainRecord> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ApprovalChainRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ApprovalChainRecordReport(title, totals, counts, clock.now());
    }
}
