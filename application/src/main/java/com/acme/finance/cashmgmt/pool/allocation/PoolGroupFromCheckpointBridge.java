package com.acme.finance.cashmgmt.pool.allocation;

import com.acme.finance.cashmgmt.liquidity.milestone.LiquidityCheckpoint;
import com.acme.finance.cashmgmt.liquidity.milestone.LiquidityCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PoolGroupFromCheckpointBridge {
    private PoolGroupFromCheckpointBridge() {}

    public static Map<String, Double> summarizeLiquidityCheckpointsForGroup(List<LiquidityCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LiquidityCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PoolGroup> derivePoolGroupsFromCheckpoint(List<LiquidityCheckpoint> items) {
        List<PoolGroup> out = new ArrayList<>();
        for (LiquidityCheckpoint item : items) {
            PoolGroup derived = PoolGroups.newPoolGroup(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double reconcilePoolGroup(PoolGroup item) {
        return LiquidityCyclePolicies.liquidityCycleWeight(3, true);
    }
}
