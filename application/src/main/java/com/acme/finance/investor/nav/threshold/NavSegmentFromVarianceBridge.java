package com.acme.finance.investor.nav.threshold;

import com.acme.finance.investor.distribution.allocation.DefaultDistributionOverridePolicies;
import com.acme.finance.investor.distribution.allocation.RollingDistributionVariance;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NavSegmentFromVarianceBridge {
    private NavSegmentFromVarianceBridge() {}

    public static Map<String, Double> summarizeRollingDistributionVariancesForSegment(List<RollingDistributionVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingDistributionVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<NavSegment> deriveNavSegmentsFromVariance(List<RollingDistributionVariance> items) {
        List<NavSegment> out = new ArrayList<>();
        for (RollingDistributionVariance item : items) {
            NavSegment derived = NavSegments.newNavSegment(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double estimateNavSegment(NavSegment item) {
        return DefaultDistributionOverridePolicies.defaultDistributionOverrideWeight(2, true);
    }
}
