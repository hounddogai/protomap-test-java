package com.acme.finance.investor.commitment.snapshot;

import com.acme.finance.investor.fund.reservation.FundRule;
import com.acme.finance.investor.fund.reservation.FundRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalCommitmentSnapshotFromRuleBridge {
    private GlobalCommitmentSnapshotFromRuleBridge() {}

    public static Map<String, Double> summarizeFundRulesForSnapshot(List<FundRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FundRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalCommitmentSnapshot> deriveGlobalCommitmentSnapshotsFromRule(List<FundRule> items) {
        List<GlobalCommitmentSnapshot> out = new ArrayList<>();
        for (FundRule item : items) {
            GlobalCommitmentSnapshot derived = GlobalCommitmentSnapshots.newGlobalCommitmentSnapshot(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planGlobalCommitmentSnapshot(GlobalCommitmentSnapshot item) {
        return FundRulePolicies.classifyFundRule(item.adjustedExposure());
    }
}
