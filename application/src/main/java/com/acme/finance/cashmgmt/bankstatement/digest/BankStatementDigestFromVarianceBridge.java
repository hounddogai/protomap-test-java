package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.cashmgmt.sweep.score.SweepBudgetPolicies;
import com.acme.finance.cashmgmt.sweep.score.WeightedSweepVariance;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BankStatementDigestFromVarianceBridge {
    private BankStatementDigestFromVarianceBridge() {}

    public static Map<String, Double> summarizeWeightedSweepVariancesForDigest(List<WeightedSweepVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedSweepVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<BankStatementDigest> deriveBankStatementDigestsFromVariance(List<WeightedSweepVariance> items) {
        List<BankStatementDigest> out = new ArrayList<>();
        for (WeightedSweepVariance item : items) {
            BankStatementDigest derived = BankStatementDigests.newBankStatementDigest(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double reconcileBankStatementDigest(BankStatementDigest item) {
        return SweepBudgetPolicies.sweepBudgetWeight(9, true);
    }
}
