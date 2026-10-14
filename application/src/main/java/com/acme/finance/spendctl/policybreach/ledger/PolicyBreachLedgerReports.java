package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PolicyBreachLedgerReports {
    private PolicyBreachLedgerReports() {}

    public static PolicyBreachLedgerReport buildPolicyBreachLedgerReport(String title, List<PolicyBreachLedger> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PolicyBreachLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PolicyBreachLedgerReport(title, totals, counts, clock.now());
    }
}
