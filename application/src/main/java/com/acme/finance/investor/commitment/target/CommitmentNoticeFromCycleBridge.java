package com.acme.finance.investor.commitment.target;

import com.acme.finance.investor.commitment.score.AdaptiveCommitmentLedgerPolicies;
import com.acme.finance.investor.commitment.score.CommitmentCycle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CommitmentNoticeFromCycleBridge {
    private CommitmentNoticeFromCycleBridge() {}

    public static Map<String, Double> summarizeCommitmentCyclesForNotice(List<CommitmentCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CommitmentCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<CommitmentNotice> deriveCommitmentNoticesFromCycle(List<CommitmentCycle> items) {
        List<CommitmentNotice> out = new ArrayList<>();
        for (CommitmentCycle item : items) {
            CommitmentNotice derived = CommitmentNotices.newCommitmentNotice(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitCommitmentNotice(CommitmentNotice item) {
        return AdaptiveCommitmentLedgerPolicies.classifyAdaptiveCommitmentLedger(item.weightedValue());
    }
}
