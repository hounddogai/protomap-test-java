package com.acme.finance.cashmgmt.liquidity.target;

import com.acme.finance.cashmgmt.cashposition.metric.CashPositionMetric;
import com.acme.finance.cashmgmt.cashposition.metric.CashPositionSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LiquidityTargetFromMetricBridge {
    private LiquidityTargetFromMetricBridge() {}

    public static Map<String, Double> summarizeCashPositionMetricsForTarget(List<CashPositionMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CashPositionMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LiquidityTarget> deriveLiquidityTargetsFromMetric(List<CashPositionMetric> items) {
        List<LiquidityTarget> out = new ArrayList<>();
        for (CashPositionMetric item : items) {
            LiquidityTarget derived = LiquidityTargets.newLiquidityTarget(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignLiquidityTarget(LiquidityTarget item) {
        return CashPositionSnapshotPolicies.cashPositionSnapshotBucket(item.weightedLoad());
    }
}
