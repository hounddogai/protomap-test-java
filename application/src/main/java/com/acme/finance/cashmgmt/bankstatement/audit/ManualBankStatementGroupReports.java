package com.acme.finance.cashmgmt.bankstatement.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualBankStatementGroupReports {
    private ManualBankStatementGroupReports() {}

    public static ManualBankStatementGroupReport buildManualBankStatementGroupReport(String title, List<ManualBankStatementGroup> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ManualBankStatementGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ManualBankStatementGroupReport(title, totals, counts, clock.now());
    }
}
