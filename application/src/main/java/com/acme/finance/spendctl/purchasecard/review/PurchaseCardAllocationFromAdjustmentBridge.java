package com.acme.finance.spendctl.purchasecard.review;

import com.acme.finance.spendctl.policybreach.forecast.CappedPolicyBreachAdjustment;
import com.acme.finance.spendctl.policybreach.forecast.CappedPolicyBreachAdjustmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PurchaseCardAllocationFromAdjustmentBridge {
    private PurchaseCardAllocationFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeCappedPolicyBreachAdjustmentsForAllocation(List<CappedPolicyBreachAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedPolicyBreachAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PurchaseCardAllocation> derivePurchaseCardAllocationsFromAdjustment(List<CappedPolicyBreachAdjustment> items) {
        List<PurchaseCardAllocation> out = new ArrayList<>();
        for (CappedPolicyBreachAdjustment item : items) {
            PurchaseCardAllocation derived = PurchaseCardAllocations.newPurchaseCardAllocation(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String mergePurchaseCardAllocation(PurchaseCardAllocation item) {
        return CappedPolicyBreachAdjustmentPolicies.cappedPolicyBreachAdjustmentBucket(item.netExposure());
    }
}
