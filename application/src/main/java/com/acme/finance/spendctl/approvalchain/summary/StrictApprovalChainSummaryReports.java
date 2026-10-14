package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictApprovalChainSummaryReports {
    private StrictApprovalChainSummaryReports() {}

    public static StrictApprovalChainSummaryReport buildStrictApprovalChainSummaryReport(String title, List<StrictApprovalChainSummary> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictApprovalChainSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictApprovalChainSummaryReport(title, totals, counts, clock.now());
    }
}
