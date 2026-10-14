package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BankStatementTargetReports {
    private BankStatementTargetReports() {}

    public static BankStatementTargetReport buildBankStatementTargetReport(String title, List<BankStatementTarget> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BankStatementTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BankStatementTargetReport(title, totals, counts, clock.now());
    }
}
