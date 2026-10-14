package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BankStatementPreferenceReports {
    private BankStatementPreferenceReports() {}

    public static BankStatementPreferenceReport buildBankStatementPreferenceReport(String title, List<BankStatementPreference> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BankStatementPreference item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BankStatementPreferenceReport(title, totals, counts, clock.now());
    }
}
