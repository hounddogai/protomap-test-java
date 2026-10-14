package com.acme.finance.cashmgmt.forecast.bundle;

import com.acme.finance.cashmgmt.liquidity.profile.LiquidityException;
import com.acme.finance.cashmgmt.liquidity.profile.LiquidityProfilePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedForecastBatchFromExceptionBridge {
    private CappedForecastBatchFromExceptionBridge() {}

    public static Map<String, Double> summarizeLiquidityExceptionsForBatch(List<LiquidityException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LiquidityException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<CappedForecastBatch> deriveCappedForecastBatchesFromException(List<LiquidityException> items) {
        List<CappedForecastBatch> out = new ArrayList<>();
        for (LiquidityException item : items) {
            CappedForecastBatch derived = CappedForecastBatches.newCappedForecastBatch(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planCappedForecastBatch(CappedForecastBatch item) {
        return LiquidityProfilePolicies.normalizeLiquidityProfileCode(item.getCode());
    }
}
