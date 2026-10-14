package com.acme.finance.cashmgmt.bankstatement.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BankStatementClaimReports {
    private BankStatementClaimReports() {}

    public static BankStatementClaimReport buildBankStatementClaimReport(String title, List<BankStatementClaim> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BankStatementClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BankStatementClaimReport(title, totals, counts, clock.now());
    }
}
