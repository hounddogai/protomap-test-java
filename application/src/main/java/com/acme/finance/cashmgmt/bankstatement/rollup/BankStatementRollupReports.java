package com.acme.finance.cashmgmt.bankstatement.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BankStatementRollupReports {
    private BankStatementRollupReports() {}

    public static BankStatementRollupReport buildBankStatementRollupReport(String title, List<BankStatementRollup> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BankStatementRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BankStatementRollupReport(title, totals, counts, clock.now());
    }
}
