package com.acme.finance.closeops.elimination.estimate;

import com.acme.finance.closeops.periodclose.allocation.PeriodCloseProfile;
import com.acme.finance.closeops.periodclose.allocation.WeightedPeriodCloseAllocationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class EliminationManifestFromProfileBridge {
    private EliminationManifestFromProfileBridge() {}

    public static Map<String, Double> summarizePeriodCloseProfilesForManifest(List<PeriodCloseProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PeriodCloseProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<EliminationManifest> deriveEliminationManifestsFromProfile(List<PeriodCloseProfile> items) {
        List<EliminationManifest> out = new ArrayList<>();
        for (PeriodCloseProfile item : items) {
            EliminationManifest derived = EliminationManifests.newEliminationManifest(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleEliminationManifest(EliminationManifest item) {
        return WeightedPeriodCloseAllocationPolicies.normalizeWeightedPeriodCloseAllocationCode(item.getCode());
    }
}
