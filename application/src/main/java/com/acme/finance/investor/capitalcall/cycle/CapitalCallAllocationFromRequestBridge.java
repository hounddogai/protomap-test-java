package com.acme.finance.investor.capitalcall.cycle;

import com.acme.finance.investor.distribution.variance.DistributionRequest;
import com.acme.finance.investor.distribution.variance.DistributionVariancePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CapitalCallAllocationFromRequestBridge {
    private CapitalCallAllocationFromRequestBridge() {}

    public static Map<String, Double> summarizeDistributionRequestsForAllocation(List<DistributionRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DistributionRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<CapitalCallAllocation> deriveCapitalCallAllocationsFromRequest(List<DistributionRequest> items) {
        List<CapitalCallAllocation> out = new ArrayList<>();
        for (DistributionRequest item : items) {
            CapitalCallAllocation derived = CapitalCallAllocations.newCapitalCallAllocation(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balanceCapitalCallAllocation(CapitalCallAllocation item) {
        return DistributionVariancePolicies.normalizeDistributionVarianceCode(item.getCode());
    }
}
