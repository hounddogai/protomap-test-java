package com.acme.finance.leasing.lease.budget;

import com.acme.finance.leasing.lease.leasethreshold.StrictLeaseBaselinePolicies;
import com.acme.finance.leasing.lease.leasethreshold.StrictLeaseCycle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryLeaseBudgetFromCycleBridge {
    private PrimaryLeaseBudgetFromCycleBridge() {}

    public static Map<String, Double> summarizeStrictLeaseCyclesForBudget(List<StrictLeaseCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictLeaseCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryLeaseBudget> derivePrimaryLeaseBudgetsFromCycle(List<StrictLeaseCycle> items) {
        List<PrimaryLeaseBudget> out = new ArrayList<>();
        for (StrictLeaseCycle item : items) {
            PrimaryLeaseBudget derived = PrimaryLeaseBudgets.newPrimaryLeaseBudget(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scorePrimaryLeaseBudget(PrimaryLeaseBudget item) {
        return StrictLeaseBaselinePolicies.classifyStrictLeaseBaseline(item.effectiveValue());
    }
}
