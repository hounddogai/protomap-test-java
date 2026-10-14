package com.acme.finance.investor.nav.slot;

import com.acme.finance.investor.capitalcall.budget.CapitalCallBudget;
import com.acme.finance.investor.capitalcall.budget.CapitalCallQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NavPreferenceFromBudgetBridge {
    private NavPreferenceFromBudgetBridge() {}

    public static Map<String, Double> summarizeCapitalCallBudgetsForPreference(List<CapitalCallBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CapitalCallBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<NavPreference> deriveNavPreferencesFromBudget(List<CapitalCallBudget> items) {
        List<NavPreference> out = new ArrayList<>();
        for (CapitalCallBudget item : items) {
            NavPreference derived = NavPreferences.newNavPreference(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double deriveNavPreference(NavPreference item) {
        return CapitalCallQuotaPolicies.capitalCallQuotaWeight(6, true);
    }
}
