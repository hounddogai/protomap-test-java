package com.acme.finance.taxops.nexus.estimate;

import com.acme.finance.taxops.filing.manifest.FilingAllocation;
import com.acme.finance.taxops.filing.manifest.FilingDigestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalNexusEstimateFromAllocationBridge {
    private GlobalNexusEstimateFromAllocationBridge() {}

    public static Map<String, Double> summarizeFilingAllocationsForEstimate(List<FilingAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalNexusEstimate> deriveGlobalNexusEstimatesFromAllocation(List<FilingAllocation> items) {
        List<GlobalNexusEstimate> out = new ArrayList<>();
        for (FilingAllocation item : items) {
            GlobalNexusEstimate derived = GlobalNexusEstimates.newGlobalNexusEstimate(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double matchGlobalNexusEstimate(GlobalNexusEstimate item) {
        return FilingDigestPolicies.filingDigestWeight(3, true);
    }
}
