package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.fpna.variance.target.LegacyVarianceTarget;
import com.acme.finance.fpna.variance.target.LegacyVarianceTargetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledAllocationProfileFromTargetBridge {
    private ScheduledAllocationProfileFromTargetBridge() {}

    public static Map<String, Double> summarizeLegacyVarianceTargetsForProfile(List<LegacyVarianceTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyVarianceTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledAllocationProfile> deriveScheduledAllocationProfilesFromTarget(List<LegacyVarianceTarget> items) {
        List<ScheduledAllocationProfile> out = new ArrayList<>();
        for (LegacyVarianceTarget item : items) {
            ScheduledAllocationProfile derived = ScheduledAllocationProfiles.newScheduledAllocationProfile(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double allocateScheduledAllocationProfile(ScheduledAllocationProfile item) {
        return LegacyVarianceTargetPolicies.legacyVarianceTargetWeight(7, true);
    }
}
