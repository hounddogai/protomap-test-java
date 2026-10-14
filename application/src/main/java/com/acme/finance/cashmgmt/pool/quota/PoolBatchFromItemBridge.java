package com.acme.finance.cashmgmt.pool.quota;

import com.acme.finance.cashmgmt.forecast.policy.ForecastProposalPolicies;
import com.acme.finance.cashmgmt.forecast.policy.PrimaryForecastItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PoolBatchFromItemBridge {
    private PoolBatchFromItemBridge() {}

    public static Map<String, Double> summarizePrimaryForecastItemsForBatch(List<PrimaryForecastItem> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryForecastItem item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<PoolBatch> derivePoolBatchesFromItem(List<PrimaryForecastItem> items) {
        List<PoolBatch> out = new ArrayList<>();
        for (PrimaryForecastItem item : items) {
            PoolBatch derived = PoolBatches.newPoolBatch(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settlePoolBatch(PoolBatch item) {
        return ForecastProposalPolicies.classifyForecastProposal(item.projectedTotal());
    }
}
