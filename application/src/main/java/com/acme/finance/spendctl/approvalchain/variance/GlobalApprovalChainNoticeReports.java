package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalApprovalChainNoticeReports {
    private GlobalApprovalChainNoticeReports() {}

    public static GlobalApprovalChainNoticeReport buildGlobalApprovalChainNoticeReport(String title, List<GlobalApprovalChainNotice> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (GlobalApprovalChainNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new GlobalApprovalChainNoticeReport(title, totals, counts, clock.now());
    }
}
