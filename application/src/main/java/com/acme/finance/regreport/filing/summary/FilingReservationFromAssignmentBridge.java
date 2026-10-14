package com.acme.finance.regreport.filing.summary;

import com.acme.finance.regreport.filing.filingcheckpoint.CappedFilingAssignment;
import com.acme.finance.regreport.filing.filingcheckpoint.ScheduledFilingCheckpointPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingReservationFromAssignmentBridge {
    private FilingReservationFromAssignmentBridge() {}

    public static Map<String, Double> summarizeCappedFilingAssignmentsForReservation(List<CappedFilingAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedFilingAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<FilingReservation> deriveFilingReservationsFromAssignment(List<CappedFilingAssignment> items) {
        List<FilingReservation> out = new ArrayList<>();
        for (CappedFilingAssignment item : items) {
            FilingReservation derived = FilingReservations.newFilingReservation(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceFilingReservation(FilingReservation item) {
        return ScheduledFilingCheckpointPolicies.normalizeScheduledFilingCheckpointCode(item.getCode());
    }
}
