package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.fpna.allocation.bundle.LegacyAllocationDigestPolicies;
import com.acme.finance.fpna.allocation.bundle.WeightedAllocationSchedule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationVarianceFromScheduleBridge {
    private AllocationVarianceFromScheduleBridge() {}

    public static Map<String, Double> summarizeWeightedAllocationSchedulesForVariance(List<WeightedAllocationSchedule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedAllocationSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationVariance> deriveAllocationVariancesFromSchedule(List<WeightedAllocationSchedule> items) {
        List<AllocationVariance> out = new ArrayList<>();
        for (WeightedAllocationSchedule item : items) {
            AllocationVariance derived = AllocationVariances.newAllocationVariance(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeAllocationVariance(AllocationVariance item) {
        return LegacyAllocationDigestPolicies.normalizeLegacyAllocationDigestCode(item.getCode());
    }
}
