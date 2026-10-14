package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyApprovalChainAllocationReports {
    private LegacyApprovalChainAllocationReports() {}

    public static LegacyApprovalChainAllocationReport buildLegacyApprovalChainAllocationReport(String title, List<LegacyApprovalChainAllocation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LegacyApprovalChainAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LegacyApprovalChainAllocationReport(title, totals, counts, clock.now());
    }
}
