package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.investor.allocation.assignment.AllocationAssignment;
import com.acme.finance.investor.allocation.assignment.AllocationReservationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CapitalCallReviewFromAssignmentBridge {
    private CapitalCallReviewFromAssignmentBridge() {}

    public static Map<String, Double> summarizeAllocationAssignmentsForReview(List<AllocationAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CapitalCallReview> deriveCapitalCallReviewsFromAssignment(List<AllocationAssignment> items) {
        List<CapitalCallReview> out = new ArrayList<>();
        for (AllocationAssignment item : items) {
            CapitalCallReview derived = CapitalCallReviews.newCapitalCallReview(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreCapitalCallReview(CapitalCallReview item) {
        return AllocationReservationPolicies.allocationReservationBucket(item.effectiveExposure());
    }
}
