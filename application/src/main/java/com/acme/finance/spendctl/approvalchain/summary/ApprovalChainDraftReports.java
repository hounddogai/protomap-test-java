package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ApprovalChainDraftReports {
    private ApprovalChainDraftReports() {}

    public static ApprovalChainDraftReport buildApprovalChainDraftReport(String title, List<ApprovalChainDraft> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ApprovalChainDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ApprovalChainDraftReport(title, totals, counts, clock.now());
    }
}
