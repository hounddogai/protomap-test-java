package com.acme.finance.spendctl.approvalchain.chainoverride;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ApprovalChainMilestoneReports {
    private ApprovalChainMilestoneReports() {}

    public static ApprovalChainMilestoneReport buildApprovalChainMilestoneReport(String title, List<ApprovalChainMilestone> items, Clock clock) {
        Map<String, List<ApprovalChainMilestone>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ApprovalChainMilestone>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ApprovalChainMilestone> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ApprovalChainMilestoneReport(title, totals, counts, clock.now());
    }
}
