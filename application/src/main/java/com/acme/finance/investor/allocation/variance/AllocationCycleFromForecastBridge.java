package com.acme.finance.investor.allocation.variance;

import com.acme.finance.investor.allocation.estimate.AllocationAgreementPolicies;
import com.acme.finance.investor.allocation.estimate.AllocationForecast;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationCycleFromForecastBridge {
    private AllocationCycleFromForecastBridge() {}

    public static Map<String, Double> summarizeAllocationForecastsForCycle(List<AllocationForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationCycle> deriveAllocationCyclesFromForecast(List<AllocationForecast> items) {
        List<AllocationCycle> out = new ArrayList<>();
        for (AllocationForecast item : items) {
            AllocationCycle derived = AllocationCycles.newAllocationCycle(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double allocateAllocationCycle(AllocationCycle item) {
        return AllocationAgreementPolicies.allocationAgreementWeight(4, true);
    }
}
