package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.spendctl.spendlimit.digest.FallbackSpendLimitDigest;
import com.acme.finance.spendctl.spendlimit.digest.PrimarySpendLimitDigestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SpendLimitScoreFromDigestBridge {
    private SpendLimitScoreFromDigestBridge() {}

    public static Map<String, Double> summarizeFallbackSpendLimitDigestsForScore(List<FallbackSpendLimitDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackSpendLimitDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SpendLimitScore> deriveSpendLimitScoresFromDigest(List<FallbackSpendLimitDigest> items) {
        List<SpendLimitScore> out = new ArrayList<>();
        for (FallbackSpendLimitDigest item : items) {
            SpendLimitScore derived = SpendLimitScores.newSpendLimitScore(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double assignSpendLimitScore(SpendLimitScore item) {
        return PrimarySpendLimitDigestPolicies.primarySpendLimitDigestWeight(2, true);
    }
}
