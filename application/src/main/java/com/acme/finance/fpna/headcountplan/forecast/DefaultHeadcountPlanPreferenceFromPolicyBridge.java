package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.fpna.planversion.policy.FallbackPlanVersionPolicy;
import com.acme.finance.fpna.planversion.policy.FallbackPlanVersionPolicyPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultHeadcountPlanPreferenceFromPolicyBridge {
    private DefaultHeadcountPlanPreferenceFromPolicyBridge() {}

    public static Map<String, Double> summarizeFallbackPlanVersionPoliciesForPreference(List<FallbackPlanVersionPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackPlanVersionPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultHeadcountPlanPreference> deriveDefaultHeadcountPlanPreferencesFromPolicy(List<FallbackPlanVersionPolicy> items) {
        List<DefaultHeadcountPlanPreference> out = new ArrayList<>();
        for (FallbackPlanVersionPolicy item : items) {
            DefaultHeadcountPlanPreference derived = DefaultHeadcountPlanPreferences.newDefaultHeadcountPlanPreference(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitDefaultHeadcountPlanPreference(DefaultHeadcountPlanPreference item) {
        return FallbackPlanVersionPolicyPolicies.normalizeFallbackPlanVersionPolicyCode(item.getCode());
    }
}
