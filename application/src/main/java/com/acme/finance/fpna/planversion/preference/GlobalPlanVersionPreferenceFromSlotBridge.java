package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.fpna.variance.preference.RegionalVarianceSlot;
import com.acme.finance.fpna.variance.preference.VariancePreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalPlanVersionPreferenceFromSlotBridge {
    private GlobalPlanVersionPreferenceFromSlotBridge() {}

    public static Map<String, Double> summarizeRegionalVarianceSlotsForPreference(List<RegionalVarianceSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalVarianceSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalPlanVersionPreference> deriveGlobalPlanVersionPreferencesFromSlot(List<RegionalVarianceSlot> items) {
        List<GlobalPlanVersionPreference> out = new ArrayList<>();
        for (RegionalVarianceSlot item : items) {
            GlobalPlanVersionPreference derived = GlobalPlanVersionPreferences.newGlobalPlanVersionPreference(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceGlobalPlanVersionPreference(GlobalPlanVersionPreference item) {
        return VariancePreferencePolicies.classifyVariancePreference(item.projectedLoad());
    }
}
