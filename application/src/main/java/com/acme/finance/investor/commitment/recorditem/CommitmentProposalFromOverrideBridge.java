package com.acme.finance.investor.commitment.recorditem;

import com.acme.finance.investor.capitalcall.forecast.CapitalCallMetricPolicies;
import com.acme.finance.investor.capitalcall.forecast.CapitalCallOverride;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CommitmentProposalFromOverrideBridge {
    private CommitmentProposalFromOverrideBridge() {}

    public static Map<String, Double> summarizeCapitalCallOverridesForProposal(List<CapitalCallOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CapitalCallOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<CommitmentProposal> deriveCommitmentProposalsFromOverride(List<CapitalCallOverride> items) {
        List<CommitmentProposal> out = new ArrayList<>();
        for (CapitalCallOverride item : items) {
            CommitmentProposal derived = CommitmentProposals.newCommitmentProposal(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchCommitmentProposal(CommitmentProposal item) {
        return CapitalCallMetricPolicies.capitalCallMetricBucket(item.adjustedLoad());
    }
}
