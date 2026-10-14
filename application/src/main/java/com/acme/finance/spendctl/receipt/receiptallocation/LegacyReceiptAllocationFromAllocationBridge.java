package com.acme.finance.spendctl.receipt.receiptallocation;

import com.acme.finance.spendctl.policybreach.forecast.PolicyBreachAllocation;
import com.acme.finance.spendctl.policybreach.forecast.PolicyBreachReviewPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyReceiptAllocationFromAllocationBridge {
    private LegacyReceiptAllocationFromAllocationBridge() {}

    public static Map<String, Double> summarizePolicyBreachAllocationsForAllocation(List<PolicyBreachAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PolicyBreachAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyReceiptAllocation> deriveLegacyReceiptAllocationsFromAllocation(List<PolicyBreachAllocation> items) {
        List<LegacyReceiptAllocation> out = new ArrayList<>();
        for (PolicyBreachAllocation item : items) {
            LegacyReceiptAllocation derived = LegacyReceiptAllocations.newLegacyReceiptAllocation(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeLegacyReceiptAllocation(LegacyReceiptAllocation item) {
        return PolicyBreachReviewPolicies.normalizePolicyBreachReviewCode(item.getCode());
    }
}
