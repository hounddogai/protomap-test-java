package com.acme.finance.spendctl.approvalchain.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalApprovalChainAllocationReports {
    private GlobalApprovalChainAllocationReports() {}

    public static GlobalApprovalChainAllocationReport buildGlobalApprovalChainAllocationReport(String title, List<GlobalApprovalChainAllocation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (GlobalApprovalChainAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new GlobalApprovalChainAllocationReport(title, totals, counts, clock.now());
    }
}
