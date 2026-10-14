package com.acme.finance.fpna.driver.summary;

import com.acme.finance.fpna.planversion.profile.PendingPlanVersionBudget;
import com.acme.finance.fpna.planversion.profile.StrictPlanVersionReservationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveDriverWindowFromBudgetBridge {
    private AdaptiveDriverWindowFromBudgetBridge() {}

    public static Map<String, Double> summarizePendingPlanVersionBudgetsForWindow(List<PendingPlanVersionBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingPlanVersionBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveDriverWindow> deriveAdaptiveDriverWindowsFromBudget(List<PendingPlanVersionBudget> items) {
        List<AdaptiveDriverWindow> out = new ArrayList<>();
        for (PendingPlanVersionBudget item : items) {
            AdaptiveDriverWindow derived = AdaptiveDriverWindows.newAdaptiveDriverWindow(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double balanceAdaptiveDriverWindow(AdaptiveDriverWindow item) {
        return StrictPlanVersionReservationPolicies.strictPlanVersionReservationWeight(7, true);
    }
}
