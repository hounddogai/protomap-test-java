package com.acme.finance.investor.fund.reservation;

import com.acme.finance.investor.commitment.assignment.CommitmentSnapshotPolicies;
import com.acme.finance.investor.commitment.assignment.PrimaryCommitmentAssignment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedFundReservationFromAssignmentBridge {
    private WeightedFundReservationFromAssignmentBridge() {}

    public static Map<String, Double> summarizePrimaryCommitmentAssignmentsForReservation(List<PrimaryCommitmentAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryCommitmentAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedFundReservation> deriveWeightedFundReservationsFromAssignment(List<PrimaryCommitmentAssignment> items) {
        List<WeightedFundReservation> out = new ArrayList<>();
        for (PrimaryCommitmentAssignment item : items) {
            WeightedFundReservation derived = WeightedFundReservations.newWeightedFundReservation(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyWeightedFundReservationExtra(WeightedFundReservation item) {
        return CommitmentSnapshotPolicies.normalizeCommitmentSnapshotCode(item.getCode());
    }
}
