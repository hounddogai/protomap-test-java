package com.acme.finance.closeops.reconciliation.reservation;

import com.acme.finance.closeops.elimination.draft.BatchedEliminationVariance;
import com.acme.finance.closeops.elimination.draft.EliminationDraftPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveReconciliationReservationFromVarianceBridge {
    private AdaptiveReconciliationReservationFromVarianceBridge() {}

    public static Map<String, Double> summarizeBatchedEliminationVariancesForReservation(List<BatchedEliminationVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedEliminationVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveReconciliationReservation> deriveAdaptiveReconciliationReservationsFromVariance(List<BatchedEliminationVariance> items) {
        List<AdaptiveReconciliationReservation> out = new ArrayList<>();
        for (BatchedEliminationVariance item : items) {
            AdaptiveReconciliationReservation derived = AdaptiveReconciliationReservations.newAdaptiveReconciliationReservation(
                    item.getCode() + "-plan",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeAdaptiveReconciliationReservation(AdaptiveReconciliationReservation item) {
        return EliminationDraftPolicies.eliminationDraftBucket(item.effectiveValue());
    }
}
