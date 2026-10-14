package com.acme.finance.spendctl.policybreach.window;

import com.acme.finance.spendctl.spendlimit.preference.SpendLimitPreference;
import com.acme.finance.spendctl.spendlimit.preference.SpendLimitPreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PolicyBreachWindowFromPreferenceBridge {
    private PolicyBreachWindowFromPreferenceBridge() {}

    public static Map<String, Double> summarizeSpendLimitPreferencesForWindow(List<SpendLimitPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SpendLimitPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PolicyBreachWindow> derivePolicyBreachWindowsFromPreference(List<SpendLimitPreference> items) {
        List<PolicyBreachWindow> out = new ArrayList<>();
        for (SpendLimitPreference item : items) {
            PolicyBreachWindow derived = PolicyBreachWindows.newPolicyBreachWindow(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settlePolicyBreachWindow(PolicyBreachWindow item) {
        return SpendLimitPreferencePolicies.classifySpendLimitPreference(item.adjustedTotal());
    }
}
