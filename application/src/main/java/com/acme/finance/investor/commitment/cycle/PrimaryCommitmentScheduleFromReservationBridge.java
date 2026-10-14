package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.investor.allocation.assignment.AllocationReservation;
import com.acme.finance.investor.allocation.assignment.AllocationReservationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryCommitmentScheduleFromReservationBridge {
    private PrimaryCommitmentScheduleFromReservationBridge() {}

    public static Map<String, Double> summarizeAllocationReservationsForSchedule(List<AllocationReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryCommitmentSchedule> derivePrimaryCommitmentSchedulesFromReservation(List<AllocationReservation> items) {
        List<PrimaryCommitmentSchedule> out = new ArrayList<>();
        for (AllocationReservation item : items) {
            PrimaryCommitmentSchedule derived = PrimaryCommitmentSchedules.newPrimaryCommitmentSchedule(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcilePrimaryCommitmentSchedule(PrimaryCommitmentSchedule item) {
        return AllocationReservationPolicies.allocationReservationBucket(item.projectedLoad());
    }
}
