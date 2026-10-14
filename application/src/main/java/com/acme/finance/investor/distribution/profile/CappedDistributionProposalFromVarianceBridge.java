package com.acme.finance.investor.distribution.profile;

import com.acme.finance.investor.commitment.digest.CommitmentDigestPolicies;
import com.acme.finance.investor.commitment.digest.CommitmentVariance;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedDistributionProposalFromVarianceBridge {
    private CappedDistributionProposalFromVarianceBridge() {}

    public static Map<String, Double> summarizeCommitmentVariancesForProposal(List<CommitmentVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CommitmentVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<CappedDistributionProposal> deriveCappedDistributionProposalsFromVariance(List<CommitmentVariance> items) {
        List<CappedDistributionProposal> out = new ArrayList<>();
        for (CommitmentVariance item : items) {
            CappedDistributionProposal derived = CappedDistributionProposals.newCappedDistributionProposal(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleCappedDistributionProposal(CappedDistributionProposal item) {
        return CommitmentDigestPolicies.classifyCommitmentDigest(item.weightedTotal());
    }
}
