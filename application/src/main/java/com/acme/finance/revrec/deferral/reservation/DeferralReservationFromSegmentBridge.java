package com.acme.finance.revrec.deferral.reservation;

import com.acme.finance.revrec.performanceobligation.obligationsegment.LegacyPerformanceObligationSegment;
import com.acme.finance.revrec.performanceobligation.obligationsegment.StrictPerformanceObligationCheckpointPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DeferralReservationFromSegmentBridge {
    private DeferralReservationFromSegmentBridge() {}

    public static Map<String, Double> summarizeLegacyPerformanceObligationSegmentsForReservation(List<LegacyPerformanceObligationSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyPerformanceObligationSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<DeferralReservation> deriveDeferralReservationsFromSegment(List<LegacyPerformanceObligationSegment> items) {
        List<DeferralReservation> out = new ArrayList<>();
        for (LegacyPerformanceObligationSegment item : items) {
            DeferralReservation derived = DeferralReservations.newDeferralReservation(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double scoreDeferralReservation(DeferralReservation item) {
        return StrictPerformanceObligationCheckpointPolicies.strictPerformanceObligationCheckpointWeight(2, true);
    }
}
