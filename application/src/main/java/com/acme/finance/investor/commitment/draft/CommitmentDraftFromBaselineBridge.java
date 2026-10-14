package com.acme.finance.investor.commitment.draft;

import com.acme.finance.investor.commitment.audit.CommitmentClaimPolicies;
import com.acme.finance.investor.commitment.audit.WeightedCommitmentBaseline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CommitmentDraftFromBaselineBridge {
    private CommitmentDraftFromBaselineBridge() {}

    public static Map<String, Double> summarizeWeightedCommitmentBaselinesForDraft(List<WeightedCommitmentBaseline> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedCommitmentBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CommitmentDraft> deriveCommitmentDraftsFromBaseline(List<WeightedCommitmentBaseline> items) {
        List<CommitmentDraft> out = new ArrayList<>();
        for (WeightedCommitmentBaseline item : items) {
            CommitmentDraft derived = CommitmentDrafts.newCommitmentDraft(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceCommitmentDraft(CommitmentDraft item) {
        return CommitmentClaimPolicies.classifyCommitmentClaim(item.effectiveValue());
    }
}
