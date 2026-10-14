package com.acme.finance.spendctl.purchasecard.review;

import com.acme.finance.spendctl.receipt.receiptallocation.LegacyReceiptAllocation;
import com.acme.finance.spendctl.receipt.receiptallocation.ReceiptExceptionPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PurchaseCardAllocationFromAllocationBridge {
    private PurchaseCardAllocationFromAllocationBridge() {}

    public static Map<String, Double> summarizeLegacyReceiptAllocationsForAllocation(List<LegacyReceiptAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyReceiptAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PurchaseCardAllocation> derivePurchaseCardAllocationsFromAllocation(List<LegacyReceiptAllocation> items) {
        List<PurchaseCardAllocation> out = new ArrayList<>();
        for (LegacyReceiptAllocation item : items) {
            PurchaseCardAllocation derived = PurchaseCardAllocations.newPurchaseCardAllocation(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scorePurchaseCardAllocation(PurchaseCardAllocation item) {
        return ReceiptExceptionPolicies.receiptExceptionBucket(item.netExposure());
    }
}
