package com.acme.finance.fpna.planversion.allocation;

import com.acme.finance.fpna.variance.profile.AdaptiveVarianceProfilePolicies;
import com.acme.finance.fpna.variance.profile.LegacyVarianceProfile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingPlanVersionItemFromProfileBridge {
    private PendingPlanVersionItemFromProfileBridge() {}

    public static Map<String, Double> summarizeLegacyVarianceProfilesForItem(List<LegacyVarianceProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyVarianceProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PendingPlanVersionItem> derivePendingPlanVersionItemsFromProfile(List<LegacyVarianceProfile> items) {
        List<PendingPlanVersionItem> out = new ArrayList<>();
        for (LegacyVarianceProfile item : items) {
            PendingPlanVersionItem derived = PendingPlanVersionItems.newPendingPlanVersionItem(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolvePendingPlanVersionItem(PendingPlanVersionItem item) {
        return AdaptiveVarianceProfilePolicies.normalizeAdaptiveVarianceProfileCode(item.getCode());
    }
}
