package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import com.acme.finance.cashmgmt.pool.notice.PoolRequestPolicies;
import com.acme.finance.cashmgmt.pool.notice.SeasonalPoolMetric;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedLiquidityNoticeFromMetricBridge {
    private BatchedLiquidityNoticeFromMetricBridge() {}

    public static Map<String, Double> summarizeSeasonalPoolMetricsForNotice(List<SeasonalPoolMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalPoolMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedLiquidityNotice> deriveBatchedLiquidityNoticesFromMetric(List<SeasonalPoolMetric> items) {
        List<BatchedLiquidityNotice> out = new ArrayList<>();
        for (SeasonalPoolMetric item : items) {
            BatchedLiquidityNotice derived = BatchedLiquidityNotices.newBatchedLiquidityNotice(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double deriveBatchedLiquidityNotice(BatchedLiquidityNotice item) {
        return PoolRequestPolicies.poolRequestWeight(1, true);
    }
}
