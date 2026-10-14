package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveBankStatementQuotaReports {
    private AdaptiveBankStatementQuotaReports() {}

    public static AdaptiveBankStatementQuotaReport buildAdaptiveBankStatementQuotaReport(String title, List<AdaptiveBankStatementQuota> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AdaptiveBankStatementQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AdaptiveBankStatementQuotaReport(title, totals, counts, clock.now());
    }
}
