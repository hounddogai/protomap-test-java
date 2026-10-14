package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ApprovalChainPreferenceReports {
    private ApprovalChainPreferenceReports() {}

    public static ApprovalChainPreferenceReport buildApprovalChainPreferenceReport(String title, List<ApprovalChainPreference> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ApprovalChainPreference item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ApprovalChainPreferenceReport(title, totals, counts, clock.now());
    }
}
