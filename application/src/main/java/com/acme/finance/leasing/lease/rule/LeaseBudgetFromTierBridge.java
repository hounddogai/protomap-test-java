package com.acme.finance.leasing.lease.rule;

import com.acme.finance.leasing.rightofuse.rollup.LenientRightOfUseTier;
import com.acme.finance.leasing.rightofuse.rollup.LenientRightOfUseTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LeaseBudgetFromTierBridge {
    private LeaseBudgetFromTierBridge() {}

    public static Map<String, Double> summarizeLenientRightOfUseTiersForBudget(List<LenientRightOfUseTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientRightOfUseTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<LeaseBudget> deriveLeaseBudgetsFromTier(List<LenientRightOfUseTier> items) {
        List<LeaseBudget> out = new ArrayList<>();
        for (LenientRightOfUseTier item : items) {
            LeaseBudget derived = LeaseBudgets.newLeaseBudget(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String planLeaseBudget(LeaseBudget item) {
        return LenientRightOfUseTierPolicies.lenientRightOfUseTierBucket(item.measuredValue());
    }
}
