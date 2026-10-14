package com.acme.finance.investor.nav.rule;

import com.acme.finance.investor.commitment.proposal.AdaptiveCommitmentProposalPolicies;
import com.acme.finance.investor.commitment.proposal.CommitmentAgreement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictNavPolicyFromAgreementBridge {
    private StrictNavPolicyFromAgreementBridge() {}

    public static Map<String, Double> summarizeCommitmentAgreementsForPolicy(List<CommitmentAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CommitmentAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<StrictNavPolicy> deriveStrictNavPoliciesFromAgreement(List<CommitmentAgreement> items) {
        List<StrictNavPolicy> out = new ArrayList<>();
        for (CommitmentAgreement item : items) {
            StrictNavPolicy derived = StrictNavPolicies.newStrictNavPolicy(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double matchStrictNavPolicy(StrictNavPolicy item) {
        return AdaptiveCommitmentProposalPolicies.adaptiveCommitmentProposalWeight(2, true);
    }
}
