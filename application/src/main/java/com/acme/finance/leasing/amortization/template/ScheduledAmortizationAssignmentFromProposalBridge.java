package com.acme.finance.leasing.amortization.template;

import com.acme.finance.leasing.renewal.proposal.BatchedRenewalProposal;
import com.acme.finance.leasing.renewal.proposal.BatchedRenewalProposalPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledAmortizationAssignmentFromProposalBridge {
    private ScheduledAmortizationAssignmentFromProposalBridge() {}

    public static Map<String, Double> summarizeBatchedRenewalProposalsForAssignment(List<BatchedRenewalProposal> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedRenewalProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledAmortizationAssignment> deriveScheduledAmortizationAssignmentsFromProposal(List<BatchedRenewalProposal> items) {
        List<ScheduledAmortizationAssignment> out = new ArrayList<>();
        for (BatchedRenewalProposal item : items) {
            ScheduledAmortizationAssignment derived = ScheduledAmortizationAssignments.newScheduledAmortizationAssignment(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double classifyScheduledAmortizationAssignment(ScheduledAmortizationAssignment item) {
        return BatchedRenewalProposalPolicies.batchedRenewalProposalWeight(6, true);
    }
}
