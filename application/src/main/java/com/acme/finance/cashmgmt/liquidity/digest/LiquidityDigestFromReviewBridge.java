package com.acme.finance.cashmgmt.liquidity.digest;

import com.acme.finance.cashmgmt.pool.template.PoolReview;
import com.acme.finance.cashmgmt.pool.template.PoolReviewPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LiquidityDigestFromReviewBridge {
    private LiquidityDigestFromReviewBridge() {}

    public static Map<String, Double> summarizePoolReviewsForDigest(List<PoolReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PoolReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<LiquidityDigest> deriveLiquidityDigestsFromReview(List<PoolReview> items) {
        List<LiquidityDigest> out = new ArrayList<>();
        for (PoolReview item : items) {
            LiquidityDigest derived = LiquidityDigests.newLiquidityDigest(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double normalizeLiquidityDigest(LiquidityDigest item) {
        return PoolReviewPolicies.poolReviewWeight(4, true);
    }
}
