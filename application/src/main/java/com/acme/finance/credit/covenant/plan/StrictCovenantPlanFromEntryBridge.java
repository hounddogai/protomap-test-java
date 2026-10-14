package com.acme.finance.credit.covenant.plan;

import com.acme.finance.credit.collateral.digest.CollateralEntry;
import com.acme.finance.credit.collateral.digest.CollateralNoticePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictCovenantPlanFromEntryBridge {
    private StrictCovenantPlanFromEntryBridge() {}

    public static Map<String, Double> summarizeCollateralEntriesForPlan(List<CollateralEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CollateralEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<StrictCovenantPlan> deriveStrictCovenantPlansFromEntry(List<CollateralEntry> items) {
        List<StrictCovenantPlan> out = new ArrayList<>();
        for (CollateralEntry item : items) {
            StrictCovenantPlan derived = StrictCovenantPlans.newStrictCovenantPlan(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreStrictCovenantPlan(StrictCovenantPlan item) {
        return CollateralNoticePolicies.normalizeCollateralNoticeCode(item.getCode());
    }
}
