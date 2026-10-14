package com.acme.finance.closeops.elimination.eliminationdraft;

import com.acme.finance.closeops.journal.reservation.JournalReservation;
import com.acme.finance.closeops.journal.reservation.JournalReservationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictEliminationSegmentFromReservationBridge {
    private StrictEliminationSegmentFromReservationBridge() {}

    public static Map<String, Double> summarizeJournalReservationsForSegment(List<JournalReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (JournalReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<StrictEliminationSegment> deriveStrictEliminationSegmentsFromReservation(List<JournalReservation> items) {
        List<StrictEliminationSegment> out = new ArrayList<>();
        for (JournalReservation item : items) {
            StrictEliminationSegment derived = StrictEliminationSegments.newStrictEliminationSegment(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double normalizeStrictEliminationSegment(StrictEliminationSegment item) {
        return JournalReservationPolicies.journalReservationWeight(4, true);
    }
}
