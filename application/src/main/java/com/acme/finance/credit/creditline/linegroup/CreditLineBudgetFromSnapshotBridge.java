package com.acme.finance.credit.creditline.linegroup;

import com.acme.finance.credit.limitbreach.snapshot.LimitBreachEstimatePolicies;
import com.acme.finance.credit.limitbreach.snapshot.LimitBreachSnapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CreditLineBudgetFromSnapshotBridge {
    private CreditLineBudgetFromSnapshotBridge() {}

    public static Map<String, Double> summarizeLimitBreachSnapshotsForBudget(List<LimitBreachSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LimitBreachSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CreditLineBudget> deriveCreditLineBudgetsFromSnapshot(List<LimitBreachSnapshot> items) {
        List<CreditLineBudget> out = new ArrayList<>();
        for (LimitBreachSnapshot item : items) {
            CreditLineBudget derived = CreditLineBudgets.newCreditLineBudget(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double projectCreditLineBudget(CreditLineBudget item) {
        return LimitBreachEstimatePolicies.limitBreachEstimateWeight(4, true);
    }
}
