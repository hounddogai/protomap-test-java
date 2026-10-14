package com.acme.finance.investor.nav.overrideitem;

import com.acme.finance.investor.allocation.claim.AllocationClaimPolicies;
import com.acme.finance.investor.allocation.claim.CappedAllocationSnapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NavOverrideFromSnapshotBridge {
    private NavOverrideFromSnapshotBridge() {}

    public static Map<String, Double> summarizeCappedAllocationSnapshotsForOverride(List<CappedAllocationSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedAllocationSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<NavOverride> deriveNavOverridesFromSnapshot(List<CappedAllocationSnapshot> items) {
        List<NavOverride> out = new ArrayList<>();
        for (CappedAllocationSnapshot item : items) {
            NavOverride derived = NavOverrides.newNavOverride(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double summarizeNavOverride(NavOverride item) {
        return AllocationClaimPolicies.allocationClaimWeight(6, true);
    }
}
