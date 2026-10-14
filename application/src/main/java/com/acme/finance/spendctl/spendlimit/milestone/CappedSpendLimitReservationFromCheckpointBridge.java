package com.acme.finance.spendctl.spendlimit.milestone;

import com.acme.finance.spendctl.purchasecard.snapshot.PurchaseCardDraftPolicies;
import com.acme.finance.spendctl.purchasecard.snapshot.ScheduledPurchaseCardCheckpoint;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedSpendLimitReservationFromCheckpointBridge {
    private CappedSpendLimitReservationFromCheckpointBridge() {}

    public static Map<String, Double> summarizeScheduledPurchaseCardCheckpointsForReservation(List<ScheduledPurchaseCardCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledPurchaseCardCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CappedSpendLimitReservation> deriveCappedSpendLimitReservationsFromCheckpoint(List<ScheduledPurchaseCardCheckpoint> items) {
        List<CappedSpendLimitReservation> out = new ArrayList<>();
        for (ScheduledPurchaseCardCheckpoint item : items) {
            CappedSpendLimitReservation derived = CappedSpendLimitReservations.newCappedSpendLimitReservation(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double summarizeCappedSpendLimitReservation(CappedSpendLimitReservation item) {
        return PurchaseCardDraftPolicies.purchaseCardDraftWeight(6, true);
    }
}
