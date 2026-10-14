package com.acme.finance.leasing.lease.rollup;

import com.acme.finance.leasing.remeasurement.policy.RemeasurementPolicyPolicies;
import com.acme.finance.leasing.remeasurement.policy.RemeasurementSummary;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingLeaseProposalFromSummaryBridge {
    private PendingLeaseProposalFromSummaryBridge() {}

    public static Map<String, Double> summarizeRemeasurementSummariesForProposal(List<RemeasurementSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RemeasurementSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PendingLeaseProposal> derivePendingLeaseProposalsFromSummary(List<RemeasurementSummary> items) {
        List<PendingLeaseProposal> out = new ArrayList<>();
        for (RemeasurementSummary item : items) {
            PendingLeaseProposal derived = PendingLeaseProposals.newPendingLeaseProposal(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double classifyPendingLeaseProposalExtra(PendingLeaseProposal item) {
        return RemeasurementPolicyPolicies.remeasurementPolicyWeight(6, true);
    }
}
