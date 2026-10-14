package com.acme.finance.investor.allocation.estimate;

import com.acme.finance.investor.commitment.milestone.CommitmentAssignment;
import com.acme.finance.investor.commitment.milestone.CommitmentMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationAgreementFromAssignmentBridge {
    private AllocationAgreementFromAssignmentBridge() {}

    public static Map<String, Double> summarizeCommitmentAssignmentsForAgreement(List<CommitmentAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CommitmentAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationAgreement> deriveAllocationAgreementsFromAssignment(List<CommitmentAssignment> items) {
        List<AllocationAgreement> out = new ArrayList<>();
        for (CommitmentAssignment item : items) {
            AllocationAgreement derived = AllocationAgreements.newAllocationAgreement(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeAllocationAgreement(AllocationAgreement item) {
        return CommitmentMetricPolicies.commitmentMetricBucket(item.projectedValue());
    }
}
