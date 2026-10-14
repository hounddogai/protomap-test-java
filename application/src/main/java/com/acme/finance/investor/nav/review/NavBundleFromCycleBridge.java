package com.acme.finance.investor.nav.review;

import com.acme.finance.investor.allocation.allocationvariance.PrimaryAllocationVariancePolicies;
import com.acme.finance.investor.allocation.allocationvariance.StrictAllocationCycle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NavBundleFromCycleBridge {
    private NavBundleFromCycleBridge() {}

    public static Map<String, Double> summarizeStrictAllocationCyclesForBundle(List<StrictAllocationCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictAllocationCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<NavBundle> deriveNavBundlesFromCycle(List<StrictAllocationCycle> items) {
        List<NavBundle> out = new ArrayList<>();
        for (StrictAllocationCycle item : items) {
            NavBundle derived = NavBundles.newNavBundle(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balanceNavBundle(NavBundle item) {
        return PrimaryAllocationVariancePolicies.primaryAllocationVarianceBucket(item.netLoad());
    }
}
