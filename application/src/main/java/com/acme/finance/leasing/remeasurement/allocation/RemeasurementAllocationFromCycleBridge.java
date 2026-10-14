package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.leasing.renewal.tier.RenewalCycle;
import com.acme.finance.leasing.renewal.tier.RenewalVariancePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RemeasurementAllocationFromCycleBridge {
    private RemeasurementAllocationFromCycleBridge() {}

    public static Map<String, Double> summarizeRenewalCyclesForAllocation(List<RenewalCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RenewalCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<RemeasurementAllocation> deriveRemeasurementAllocationsFromCycle(List<RenewalCycle> items) {
        List<RemeasurementAllocation> out = new ArrayList<>();
        for (RenewalCycle item : items) {
            RemeasurementAllocation derived = RemeasurementAllocations.newRemeasurementAllocation(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveRemeasurementAllocation(RemeasurementAllocation item) {
        return RenewalVariancePolicies.renewalVarianceBucket(item.weightedTotal());
    }
}
