package com.acme.finance.closeops.periodclose.closewindow;

import com.acme.finance.closeops.consolidation.consolidationtarget.ConsolidationBudget;
import com.acme.finance.closeops.consolidation.consolidationtarget.ConsolidationBudgetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptivePeriodCloseWindowFromBudgetBridge {
    private AdaptivePeriodCloseWindowFromBudgetBridge() {}

    public static Map<String, Double> summarizeConsolidationBudgetsForWindow(List<ConsolidationBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ConsolidationBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptivePeriodCloseWindow> deriveAdaptivePeriodCloseWindowsFromBudget(List<ConsolidationBudget> items) {
        List<AdaptivePeriodCloseWindow> out = new ArrayList<>();
        for (ConsolidationBudget item : items) {
            AdaptivePeriodCloseWindow derived = AdaptivePeriodCloseWindows.newAdaptivePeriodCloseWindow(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double applyAdaptivePeriodCloseWindow(AdaptivePeriodCloseWindow item) {
        return ConsolidationBudgetPolicies.consolidationBudgetWeight(9, true);
    }
}
