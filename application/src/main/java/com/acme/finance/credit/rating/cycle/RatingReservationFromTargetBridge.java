package com.acme.finance.credit.rating.cycle;

import com.acme.finance.credit.covenant.covenantrecord.CovenantSummaryPolicies;
import com.acme.finance.credit.covenant.covenantrecord.LegacyCovenantTarget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RatingReservationFromTargetBridge {
    private RatingReservationFromTargetBridge() {}

    public static Map<String, Double> summarizeLegacyCovenantTargetsForReservation(List<LegacyCovenantTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyCovenantTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RatingReservation> deriveRatingReservationsFromTarget(List<LegacyCovenantTarget> items) {
        List<RatingReservation> out = new ArrayList<>();
        for (LegacyCovenantTarget item : items) {
            RatingReservation derived = RatingReservations.newRatingReservation(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double splitRatingReservation(RatingReservation item) {
        return CovenantSummaryPolicies.covenantSummaryWeight(1, true);
    }
}
