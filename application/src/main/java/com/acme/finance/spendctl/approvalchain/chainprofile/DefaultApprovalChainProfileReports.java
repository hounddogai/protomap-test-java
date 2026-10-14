package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultApprovalChainProfileReports {
    private DefaultApprovalChainProfileReports() {}

    public static DefaultApprovalChainProfileReport buildDefaultApprovalChainProfileReport(String title, List<DefaultApprovalChainProfile> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DefaultApprovalChainProfile item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DefaultApprovalChainProfileReport(title, totals, counts, clock.now());
    }
}
