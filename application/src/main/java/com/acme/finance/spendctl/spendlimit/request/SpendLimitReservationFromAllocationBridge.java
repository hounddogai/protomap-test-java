package com.acme.finance.spendctl.spendlimit.request;

import com.acme.finance.spendctl.purchasecard.review.PurchaseCardAllocation;
import com.acme.finance.spendctl.purchasecard.review.PurchaseCardAllocationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SpendLimitReservationFromAllocationBridge {
    private SpendLimitReservationFromAllocationBridge() {}

    public static Map<String, Double> summarizePurchaseCardAllocationsForReservation(List<PurchaseCardAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PurchaseCardAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<SpendLimitReservation> deriveSpendLimitReservationsFromAllocation(List<PurchaseCardAllocation> items) {
        List<SpendLimitReservation> out = new ArrayList<>();
        for (PurchaseCardAllocation item : items) {
            SpendLimitReservation derived = SpendLimitReservations.newSpendLimitReservation(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeSpendLimitReservation(SpendLimitReservation item) {
        return PurchaseCardAllocationPolicies.classifyPurchaseCardAllocation(item.effectiveExposure());
    }
}
