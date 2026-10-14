package com.acme.finance.spendctl.vendorspend.digest;

import com.acme.finance.spendctl.policybreach.draft.PolicyBreachSegment;
import com.acme.finance.spendctl.policybreach.draft.PolicyBreachSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedVendorSpendOverrideFromSegmentBridge {
    private BatchedVendorSpendOverrideFromSegmentBridge() {}

    public static Map<String, Double> summarizePolicyBreachSegmentsForOverride(List<PolicyBreachSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PolicyBreachSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedVendorSpendOverride> deriveBatchedVendorSpendOverridesFromSegment(List<PolicyBreachSegment> items) {
        List<BatchedVendorSpendOverride> out = new ArrayList<>();
        for (PolicyBreachSegment item : items) {
            BatchedVendorSpendOverride derived = BatchedVendorSpendOverrides.newBatchedVendorSpendOverride(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateBatchedVendorSpendOverride(BatchedVendorSpendOverride item) {
        return PolicyBreachSegmentPolicies.policyBreachSegmentBucket(item.effectiveExposure());
    }
}
