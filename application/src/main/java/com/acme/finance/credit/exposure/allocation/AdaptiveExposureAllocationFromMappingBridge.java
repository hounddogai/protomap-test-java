package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.credit.covenant.mapping.CovenantMapping;
import com.acme.finance.credit.covenant.mapping.CovenantScorePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveExposureAllocationFromMappingBridge {
    private AdaptiveExposureAllocationFromMappingBridge() {}

    public static Map<String, Double> summarizeCovenantMappingsForAllocation(List<CovenantMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CovenantMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveExposureAllocation> deriveAdaptiveExposureAllocationsFromMapping(List<CovenantMapping> items) {
        List<AdaptiveExposureAllocation> out = new ArrayList<>();
        for (CovenantMapping item : items) {
            AdaptiveExposureAllocation derived = AdaptiveExposureAllocations.newAdaptiveExposureAllocation(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveAdaptiveExposureAllocation(AdaptiveExposureAllocation item) {
        return CovenantScorePolicies.normalizeCovenantScoreCode(item.getCode());
    }
}
