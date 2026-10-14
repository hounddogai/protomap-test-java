package com.acme.finance.investor.allocation.entry;

import com.acme.finance.investor.allocation.variance.AllocationVariance;
import com.acme.finance.investor.allocation.variance.AllocationVariancePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationMappingFromVarianceBridge {
    private AllocationMappingFromVarianceBridge() {}

    public static Map<String, Double> summarizeAllocationVariancesForMapping(List<AllocationVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationMapping> deriveAllocationMappingsFromVariance(List<AllocationVariance> items) {
        List<AllocationMapping> out = new ArrayList<>();
        for (AllocationVariance item : items) {
            AllocationMapping derived = AllocationMappings.newAllocationMapping(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeAllocationMapping(AllocationMapping item) {
        return AllocationVariancePolicies.classifyAllocationVariance(item.measuredValue());
    }
}
