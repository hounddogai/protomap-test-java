package com.acme.finance.cashmgmt.liquidity.target;

import com.acme.finance.cashmgmt.pool.target.PoolBaseline;
import com.acme.finance.cashmgmt.pool.target.PoolTargetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LiquidityThresholdFromBaselineBridge {
    private LiquidityThresholdFromBaselineBridge() {}

    public static Map<String, Double> summarizePoolBaselinesForThreshold(List<PoolBaseline> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PoolBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<LiquidityThreshold> deriveLiquidityThresholdsFromBaseline(List<PoolBaseline> items) {
        List<LiquidityThreshold> out = new ArrayList<>();
        for (PoolBaseline item : items) {
            LiquidityThreshold derived = LiquidityThresholds.newLiquidityThreshold(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double allocateLiquidityThreshold(LiquidityThreshold item) {
        return PoolTargetPolicies.poolTargetWeight(5, true);
    }
}
