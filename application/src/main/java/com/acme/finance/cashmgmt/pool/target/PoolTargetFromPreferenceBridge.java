package com.acme.finance.cashmgmt.pool.target;

import com.acme.finance.cashmgmt.liquidity.profile.LiquidityPreference;
import com.acme.finance.cashmgmt.liquidity.profile.LiquidityPreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PoolTargetFromPreferenceBridge {
    private PoolTargetFromPreferenceBridge() {}

    public static Map<String, Double> summarizeLiquidityPreferencesForTarget(List<LiquidityPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LiquidityPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<PoolTarget> derivePoolTargetsFromPreference(List<LiquidityPreference> items) {
        List<PoolTarget> out = new ArrayList<>();
        for (LiquidityPreference item : items) {
            PoolTarget derived = PoolTargets.newPoolTarget(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyPoolTargetExtra(PoolTarget item) {
        return LiquidityPreferencePolicies.liquidityPreferenceBucket(item.weightedVolume());
    }
}
