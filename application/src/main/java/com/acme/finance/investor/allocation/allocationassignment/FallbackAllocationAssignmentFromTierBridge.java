package com.acme.finance.investor.allocation.allocationassignment;

import com.acme.finance.investor.commitment.draft.CommitmentTier;
import com.acme.finance.investor.commitment.draft.CommitmentTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackAllocationAssignmentFromTierBridge {
    private FallbackAllocationAssignmentFromTierBridge() {}

    public static Map<String, Double> summarizeCommitmentTiersForAssignment(List<CommitmentTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CommitmentTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackAllocationAssignment> deriveFallbackAllocationAssignmentsFromTier(List<CommitmentTier> items) {
        List<FallbackAllocationAssignment> out = new ArrayList<>();
        for (CommitmentTier item : items) {
            FallbackAllocationAssignment derived = FallbackAllocationAssignments.newFallbackAllocationAssignment(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyFallbackAllocationAssignmentExtra(FallbackAllocationAssignment item) {
        return CommitmentTierPolicies.commitmentTierBucket(item.effectiveLoad());
    }
}
