package com.acme.finance.cashmgmt.sweep.checkpoint;

import com.acme.finance.cashmgmt.pool.quota.PoolBatch;
import com.acme.finance.cashmgmt.pool.quota.PoolBatchPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SweepQuotaFromBatchBridge {
    private SweepQuotaFromBatchBridge() {}

    public static Map<String, Double> summarizePoolBatchesForQuota(List<PoolBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PoolBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<SweepQuota> deriveSweepQuotasFromBatch(List<PoolBatch> items) {
        List<SweepQuota> out = new ArrayList<>();
        for (PoolBatch item : items) {
            SweepQuota derived = SweepQuotas.newSweepQuota(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeSweepQuota(SweepQuota item) {
        return PoolBatchPolicies.poolBatchBucket(item.projectedTotal());
    }
}
