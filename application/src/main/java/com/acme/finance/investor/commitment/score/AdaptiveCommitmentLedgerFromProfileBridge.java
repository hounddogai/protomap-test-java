package com.acme.finance.investor.commitment.score;

import com.acme.finance.investor.commitment.recorditem.CommitmentProfile;
import com.acme.finance.investor.commitment.recorditem.CommitmentProposalPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveCommitmentLedgerFromProfileBridge {
    private AdaptiveCommitmentLedgerFromProfileBridge() {}

    public static Map<String, Double> summarizeCommitmentProfilesForLedger(List<CommitmentProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CommitmentProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveCommitmentLedger> deriveAdaptiveCommitmentLedgersFromProfile(List<CommitmentProfile> items) {
        List<AdaptiveCommitmentLedger> out = new ArrayList<>();
        for (CommitmentProfile item : items) {
            AdaptiveCommitmentLedger derived = AdaptiveCommitmentLedgers.newAdaptiveCommitmentLedger(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankAdaptiveCommitmentLedger(AdaptiveCommitmentLedger item) {
        return CommitmentProposalPolicies.normalizeCommitmentProposalCode(item.getCode());
    }
}
