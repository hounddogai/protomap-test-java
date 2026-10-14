package com.acme.finance.spendctl.spendlimit.notice;

import com.acme.finance.spendctl.purchasecard.budget.PurchaseCardBudget;
import com.acme.finance.spendctl.purchasecard.budget.PurchaseCardGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingSpendLimitPreferenceFromBudgetBridge {
    private RollingSpendLimitPreferenceFromBudgetBridge() {}

    public static Map<String, Double> summarizePurchaseCardBudgetsForPreference(List<PurchaseCardBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PurchaseCardBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RollingSpendLimitPreference> deriveRollingSpendLimitPreferencesFromBudget(List<PurchaseCardBudget> items) {
        List<RollingSpendLimitPreference> out = new ArrayList<>();
        for (PurchaseCardBudget item : items) {
            RollingSpendLimitPreference derived = RollingSpendLimitPreferences.newRollingSpendLimitPreference(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double normalizeRollingSpendLimitPreference(RollingSpendLimitPreference item) {
        return PurchaseCardGroupPolicies.purchaseCardGroupWeight(8, true);
    }
}
