package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.fpna.variance.profile.AdaptiveVarianceProfilePolicies;
import com.acme.finance.fpna.variance.profile.LegacyVarianceProfile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingHeadcountPlanOverrideFromProfileBridge {
    private PendingHeadcountPlanOverrideFromProfileBridge() {}

    public static Map<String, Double> summarizeLegacyVarianceProfilesForOverride(List<LegacyVarianceProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyVarianceProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PendingHeadcountPlanOverride> derivePendingHeadcountPlanOverridesFromProfile(List<LegacyVarianceProfile> items) {
        List<PendingHeadcountPlanOverride> out = new ArrayList<>();
        for (LegacyVarianceProfile item : items) {
            PendingHeadcountPlanOverride derived = PendingHeadcountPlanOverrides.newPendingHeadcountPlanOverride(
                    item.getCode() + "-plan",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergePendingHeadcountPlanOverride(PendingHeadcountPlanOverride item) {
        return AdaptiveVarianceProfilePolicies.normalizeAdaptiveVarianceProfileCode(item.getCode());
    }
}
