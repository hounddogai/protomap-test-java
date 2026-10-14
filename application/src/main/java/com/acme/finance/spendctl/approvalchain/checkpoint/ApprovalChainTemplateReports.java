package com.acme.finance.spendctl.approvalchain.checkpoint;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ApprovalChainTemplateReports {
    private ApprovalChainTemplateReports() {}

    public static ApprovalChainTemplateReport buildApprovalChainTemplateReport(String title, List<ApprovalChainTemplate> items, Clock clock) {
        Map<String, List<ApprovalChainTemplate>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ApprovalChainTemplate>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ApprovalChainTemplate> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ApprovalChainTemplateReport(title, totals, counts, clock.now());
    }
}
