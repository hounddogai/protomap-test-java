package com.acme.finance.credit.creditline.budget;

import com.acme.finance.credit.collateral.snapshot.CollateralSnapshot;
import com.acme.finance.credit.collateral.snapshot.CollateralSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultCreditLineBudgetFromSnapshotBridge {
    private DefaultCreditLineBudgetFromSnapshotBridge() {}

    public static Map<String, Double> summarizeCollateralSnapshotsForBudget(List<CollateralSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CollateralSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultCreditLineBudget> deriveDefaultCreditLineBudgetsFromSnapshot(List<CollateralSnapshot> items) {
        List<DefaultCreditLineBudget> out = new ArrayList<>();
        for (CollateralSnapshot item : items) {
            DefaultCreditLineBudget derived = DefaultCreditLineBudgets.newDefaultCreditLineBudget(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String assignDefaultCreditLineBudget(DefaultCreditLineBudget item) {
        return CollateralSnapshotPolicies.normalizeCollateralSnapshotCode(item.getCode());
    }
}
