package com.acme.finance.cashmgmt.bankstatement.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BankStatementEstimateReports {
    private BankStatementEstimateReports() {}

    public static BankStatementEstimateReport buildBankStatementEstimateReport(String title, List<BankStatementEstimate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BankStatementEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BankStatementEstimateReport(title, totals, counts, clock.now());
    }
}
