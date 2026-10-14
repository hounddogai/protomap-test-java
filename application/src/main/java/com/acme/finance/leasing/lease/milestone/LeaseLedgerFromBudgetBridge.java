package com.acme.finance.leasing.lease.milestone;

import com.acme.finance.leasing.remeasurement.baseline.StrictRemeasurementBudget;
import com.acme.finance.leasing.remeasurement.baseline.StrictRemeasurementBudgetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LeaseLedgerFromBudgetBridge {
    private LeaseLedgerFromBudgetBridge() {}

    public static Map<String, Double> summarizeStrictRemeasurementBudgetsForLedger(List<StrictRemeasurementBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictRemeasurementBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LeaseLedger> deriveLeaseLedgersFromBudget(List<StrictRemeasurementBudget> items) {
        List<LeaseLedger> out = new ArrayList<>();
        for (StrictRemeasurementBudget item : items) {
            LeaseLedger derived = LeaseLedgers.newLeaseLedger(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double balanceLeaseLedger(LeaseLedger item) {
        return StrictRemeasurementBudgetPolicies.strictRemeasurementBudgetWeight(7, true);
    }
}
