package com.acme.finance.fpna.variance.recorditem;

import com.acme.finance.fpna.allocation.estimate.AllocationSchedulePolicies;
import com.acme.finance.fpna.allocation.estimate.AllocationThreshold;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VariancePolicyFromThresholdBridge {
    private VariancePolicyFromThresholdBridge() {}

    public static Map<String, Double> summarizeAllocationThresholdsForPolicy(List<AllocationThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<VariancePolicy> deriveVariancePoliciesFromThreshold(List<AllocationThreshold> items) {
        List<VariancePolicy> out = new ArrayList<>();
        for (AllocationThreshold item : items) {
            VariancePolicy derived = VariancePolicies.newVariancePolicy(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeVariancePolicy(VariancePolicy item) {
        return AllocationSchedulePolicies.allocationScheduleBucket(item.netTotal());
    }
}
