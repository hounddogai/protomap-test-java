package com.acme.finance.spendctl.policybreach.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryPolicyBreachLedgerReports {
    private PrimaryPolicyBreachLedgerReports() {}

    public static PrimaryPolicyBreachLedgerReport buildPrimaryPolicyBreachLedgerReport(String title, List<PrimaryPolicyBreachLedger> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PrimaryPolicyBreachLedger item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PrimaryPolicyBreachLedgerReport(title, totals, counts, clock.now());
    }
}
