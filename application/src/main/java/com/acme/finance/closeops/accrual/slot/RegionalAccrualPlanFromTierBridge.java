package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.closeops.periodclose.tier.ManualPeriodCloseTier;
import com.acme.finance.closeops.periodclose.tier.ManualPeriodCloseTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalAccrualPlanFromTierBridge {
    private RegionalAccrualPlanFromTierBridge() {}

    public static Map<String, Double> summarizeManualPeriodCloseTiersForPlan(List<ManualPeriodCloseTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualPeriodCloseTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalAccrualPlan> deriveRegionalAccrualPlansFromTier(List<ManualPeriodCloseTier> items) {
        List<RegionalAccrualPlan> out = new ArrayList<>();
        for (ManualPeriodCloseTier item : items) {
            RegionalAccrualPlan derived = RegionalAccrualPlans.newRegionalAccrualPlan(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateRegionalAccrualPlan(RegionalAccrualPlan item) {
        return ManualPeriodCloseTierPolicies.normalizeManualPeriodCloseTierCode(item.getCode());
    }
}
