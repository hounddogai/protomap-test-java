package com.acme.finance.investor.allocation.assignment;

import com.acme.finance.investor.allocation.allocationwindow.BatchedAllocationAgreementPolicies;
import com.acme.finance.investor.allocation.allocationwindow.WeightedAllocationEstimate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationBundleFromEstimateBridge {
    private AllocationBundleFromEstimateBridge() {}

    public static Map<String, Double> summarizeWeightedAllocationEstimatesForBundle(List<WeightedAllocationEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedAllocationEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationBundle> deriveAllocationBundlesFromEstimate(List<WeightedAllocationEstimate> items) {
        List<AllocationBundle> out = new ArrayList<>();
        for (WeightedAllocationEstimate item : items) {
            AllocationBundle derived = AllocationBundles.newAllocationBundle(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankAllocationBundle(AllocationBundle item) {
        return BatchedAllocationAgreementPolicies.classifyBatchedAllocationAgreement(item.measuredValue());
    }
}
