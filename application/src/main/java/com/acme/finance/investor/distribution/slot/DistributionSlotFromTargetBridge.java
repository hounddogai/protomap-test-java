package com.acme.finance.investor.distribution.slot;

import com.acme.finance.investor.nav.rule.NavTarget;
import com.acme.finance.investor.nav.rule.StrictNavPolicyPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DistributionSlotFromTargetBridge {
    private DistributionSlotFromTargetBridge() {}

    public static Map<String, Double> summarizeNavTargetsForSlot(List<NavTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NavTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<DistributionSlot> deriveDistributionSlotsFromTarget(List<NavTarget> items) {
        List<DistributionSlot> out = new ArrayList<>();
        for (NavTarget item : items) {
            DistributionSlot derived = DistributionSlots.newDistributionSlot(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveDistributionSlot(DistributionSlot item) {
        return StrictNavPolicyPolicies.strictNavPolicyBucket(item.weightedTotal());
    }
}
