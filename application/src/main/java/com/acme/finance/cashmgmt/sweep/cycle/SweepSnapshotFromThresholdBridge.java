package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.cashmgmt.liquidity.target.LiquidityTargetPolicies;
import com.acme.finance.cashmgmt.liquidity.target.LiquidityThreshold;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SweepSnapshotFromThresholdBridge {
    private SweepSnapshotFromThresholdBridge() {}

    public static Map<String, Double> summarizeLiquidityThresholdsForSnapshot(List<LiquidityThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LiquidityThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<SweepSnapshot> deriveSweepSnapshotsFromThreshold(List<LiquidityThreshold> items) {
        List<SweepSnapshot> out = new ArrayList<>();
        for (LiquidityThreshold item : items) {
            SweepSnapshot derived = SweepSnapshots.newSweepSnapshot(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double settleSweepSnapshot(SweepSnapshot item) {
        return LiquidityTargetPolicies.liquidityTargetWeight(8, true);
    }
}
