package com.acme.finance.leasing.lease.slot;

import com.acme.finance.leasing.rightofuse.digest.RegionalRightOfUseBudget;
import com.acme.finance.leasing.rightofuse.digest.RegionalRightOfUseBudgetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualLeaseBaselineFromBudgetBridge {
    private ManualLeaseBaselineFromBudgetBridge() {}

    public static Map<String, Double> summarizeRegionalRightOfUseBudgetsForBaseline(List<RegionalRightOfUseBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalRightOfUseBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ManualLeaseBaseline> deriveManualLeaseBaselinesFromBudget(List<RegionalRightOfUseBudget> items) {
        List<ManualLeaseBaseline> out = new ArrayList<>();
        for (RegionalRightOfUseBudget item : items) {
            ManualLeaseBaseline derived = ManualLeaseBaselines.newManualLeaseBaseline(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double reconcileManualLeaseBaseline(ManualLeaseBaseline item) {
        return RegionalRightOfUseBudgetPolicies.regionalRightOfUseBudgetWeight(6, true);
    }
}
