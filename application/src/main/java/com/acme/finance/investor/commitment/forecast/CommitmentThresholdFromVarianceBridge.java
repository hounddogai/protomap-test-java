package com.acme.finance.investor.commitment.forecast;

import com.acme.finance.investor.fund.metric.FundScorePolicies;
import com.acme.finance.investor.fund.metric.FundVariance;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CommitmentThresholdFromVarianceBridge {
    private CommitmentThresholdFromVarianceBridge() {}

    public static Map<String, Double> summarizeFundVariancesForThreshold(List<FundVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FundVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CommitmentThreshold> deriveCommitmentThresholdsFromVariance(List<FundVariance> items) {
        List<CommitmentThreshold> out = new ArrayList<>();
        for (FundVariance item : items) {
            CommitmentThreshold derived = CommitmentThresholds.newCommitmentThreshold(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double computeCommitmentThreshold(CommitmentThreshold item) {
        return FundScorePolicies.fundScoreWeight(1, true);
    }
}
