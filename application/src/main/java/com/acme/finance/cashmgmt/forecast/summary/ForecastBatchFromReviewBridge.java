package com.acme.finance.cashmgmt.forecast.summary;

import com.acme.finance.cashmgmt.pool.template.PoolLedgerPolicies;
import com.acme.finance.cashmgmt.pool.template.PoolReview;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ForecastBatchFromReviewBridge {
    private ForecastBatchFromReviewBridge() {}

    public static Map<String, Double> summarizePoolReviewsForBatch(List<PoolReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PoolReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<ForecastBatch> deriveForecastBatchesFromReview(List<PoolReview> items) {
        List<ForecastBatch> out = new ArrayList<>();
        for (PoolReview item : items) {
            ForecastBatch derived = ForecastBatches.newForecastBatch(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveForecastBatch(ForecastBatch item) {
        return PoolLedgerPolicies.normalizePoolLedgerCode(item.getCode());
    }
}
