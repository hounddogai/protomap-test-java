package com.acme.finance.spendctl.receipt.plan;

import com.acme.finance.spendctl.purchasecard.adjustment.ScheduledPurchaseCardBundle;
import com.acme.finance.spendctl.purchasecard.adjustment.WeightedPurchaseCardBundlePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalReceiptReservationFromBundleBridge {
    private GlobalReceiptReservationFromBundleBridge() {}

    public static Map<String, Double> summarizeScheduledPurchaseCardBundlesForReservation(List<ScheduledPurchaseCardBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledPurchaseCardBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalReceiptReservation> deriveGlobalReceiptReservationsFromBundle(List<ScheduledPurchaseCardBundle> items) {
        List<GlobalReceiptReservation> out = new ArrayList<>();
        for (ScheduledPurchaseCardBundle item : items) {
            GlobalReceiptReservation derived = GlobalReceiptReservations.newGlobalReceiptReservation(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double normalizeGlobalReceiptReservation(GlobalReceiptReservation item) {
        return WeightedPurchaseCardBundlePolicies.weightedPurchaseCardBundleWeight(6, true);
    }
}
