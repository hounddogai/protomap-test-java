package com.acme.finance.cashmgmt.sweep.notice;

import com.acme.finance.cashmgmt.liquidity.digest.LiquiditySegment;
import com.acme.finance.cashmgmt.liquidity.digest.LiquiditySegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SweepThresholdFromSegmentBridge {
    private SweepThresholdFromSegmentBridge() {}

    public static Map<String, Double> summarizeLiquiditySegmentsForThreshold(List<LiquiditySegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LiquiditySegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<SweepThreshold> deriveSweepThresholdsFromSegment(List<LiquiditySegment> items) {
        List<SweepThreshold> out = new ArrayList<>();
        for (LiquiditySegment item : items) {
            SweepThreshold derived = SweepThresholds.newSweepThreshold(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double scoreSweepThreshold(SweepThreshold item) {
        return LiquiditySegmentPolicies.liquiditySegmentWeight(8, true);
    }
}
