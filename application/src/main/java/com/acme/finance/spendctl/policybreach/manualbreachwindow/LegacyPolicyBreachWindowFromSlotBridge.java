package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import com.acme.finance.spendctl.spendlimit.limitrule.BatchedSpendLimitSlot;
import com.acme.finance.spendctl.spendlimit.limitrule.WeightedSpendLimitRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyPolicyBreachWindowFromSlotBridge {
    private LegacyPolicyBreachWindowFromSlotBridge() {}

    public static Map<String, Double> summarizeBatchedSpendLimitSlotsForWindow(List<BatchedSpendLimitSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedSpendLimitSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyPolicyBreachWindow> deriveLegacyPolicyBreachWindowsFromSlot(List<BatchedSpendLimitSlot> items) {
        List<LegacyPolicyBreachWindow> out = new ArrayList<>();
        for (BatchedSpendLimitSlot item : items) {
            LegacyPolicyBreachWindow derived = LegacyPolicyBreachWindows.newLegacyPolicyBreachWindow(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitLegacyPolicyBreachWindow(LegacyPolicyBreachWindow item) {
        return WeightedSpendLimitRulePolicies.weightedSpendLimitRuleBucket(item.adjustedVolume());
    }
}
