package com.acme.finance.credit.limitbreach.preference;

import com.acme.finance.credit.covenant.recorditem.CovenantBudget;
import com.acme.finance.credit.covenant.recorditem.CovenantBudgetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalLimitBreachSnapshotFromBudgetBridge {
    private RegionalLimitBreachSnapshotFromBudgetBridge() {}

    public static Map<String, Double> summarizeCovenantBudgetsForSnapshot(List<CovenantBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CovenantBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalLimitBreachSnapshot> deriveRegionalLimitBreachSnapshotsFromBudget(List<CovenantBudget> items) {
        List<RegionalLimitBreachSnapshot> out = new ArrayList<>();
        for (CovenantBudget item : items) {
            RegionalLimitBreachSnapshot derived = RegionalLimitBreachSnapshots.newRegionalLimitBreachSnapshot(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectRegionalLimitBreachSnapshot(RegionalLimitBreachSnapshot item) {
        return CovenantBudgetPolicies.classifyCovenantBudget(item.projectedVolume());
    }
}
