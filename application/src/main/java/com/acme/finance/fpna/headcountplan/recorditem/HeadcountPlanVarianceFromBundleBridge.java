package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.fpna.allocation.overrideitem.AllocationBundle;
import com.acme.finance.fpna.allocation.overrideitem.AllocationReviewPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class HeadcountPlanVarianceFromBundleBridge {
    private HeadcountPlanVarianceFromBundleBridge() {}

    public static Map<String, Double> summarizeAllocationBundlesForVariance(List<AllocationBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<HeadcountPlanVariance> deriveHeadcountPlanVariancesFromBundle(List<AllocationBundle> items) {
        List<HeadcountPlanVariance> out = new ArrayList<>();
        for (AllocationBundle item : items) {
            HeadcountPlanVariance derived = HeadcountPlanVariances.newHeadcountPlanVariance(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String matchHeadcountPlanVariance(HeadcountPlanVariance item) {
        return AllocationReviewPolicies.normalizeAllocationReviewCode(item.getCode());
    }
}
