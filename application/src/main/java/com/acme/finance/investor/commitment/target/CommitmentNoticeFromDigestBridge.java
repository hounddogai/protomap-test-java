package com.acme.finance.investor.commitment.target;

import com.acme.finance.investor.capitalcall.budget.CapitalCallBudgetPolicies;
import com.acme.finance.investor.capitalcall.budget.CapitalCallDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CommitmentNoticeFromDigestBridge {
    private CommitmentNoticeFromDigestBridge() {}

    public static Map<String, Double> summarizeCapitalCallDigestsForNotice(List<CapitalCallDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CapitalCallDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CommitmentNotice> deriveCommitmentNoticesFromDigest(List<CapitalCallDigest> items) {
        List<CommitmentNotice> out = new ArrayList<>();
        for (CapitalCallDigest item : items) {
            CommitmentNotice derived = CommitmentNotices.newCommitmentNotice(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double planCommitmentNotice(CommitmentNotice item) {
        return CapitalCallBudgetPolicies.capitalCallBudgetWeight(9, true);
    }
}
