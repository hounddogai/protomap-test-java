package com.acme.finance.cashmgmt.liquidity.digest;

import com.acme.finance.cashmgmt.sweep.profile.SweepCyclePolicies;
import com.acme.finance.cashmgmt.sweep.profile.SweepGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LiquidityDigestFromGroupBridge {
    private LiquidityDigestFromGroupBridge() {}

    public static Map<String, Double> summarizeSweepGroupsForDigest(List<SweepGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SweepGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LiquidityDigest> deriveLiquidityDigestsFromGroup(List<SweepGroup> items) {
        List<LiquidityDigest> out = new ArrayList<>();
        for (SweepGroup item : items) {
            LiquidityDigest derived = LiquidityDigests.newLiquidityDigest(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double classifyLiquidityDigestExtra(LiquidityDigest item) {
        return SweepCyclePolicies.sweepCycleWeight(7, true);
    }
}
