package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BankStatementQuotaReports {
    private BankStatementQuotaReports() {}

    public static BankStatementQuotaReport buildBankStatementQuotaReport(String title, List<BankStatementQuota> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BankStatementQuota item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BankStatementQuotaReport(title, totals, counts, clock.now());
    }
}
