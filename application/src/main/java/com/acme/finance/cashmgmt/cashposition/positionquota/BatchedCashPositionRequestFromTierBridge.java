package com.acme.finance.cashmgmt.cashposition.positionquota;

import com.acme.finance.cashmgmt.liquidity.liquiditytier.LegacyLiquidityTier;
import com.acme.finance.cashmgmt.liquidity.liquiditytier.ManualLiquiditySchedulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedCashPositionRequestFromTierBridge {
    private BatchedCashPositionRequestFromTierBridge() {}

    public static Map<String, Double> summarizeLegacyLiquidityTiersForRequest(List<LegacyLiquidityTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyLiquidityTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedCashPositionRequest> deriveBatchedCashPositionRequestsFromTier(List<LegacyLiquidityTier> items) {
        List<BatchedCashPositionRequest> out = new ArrayList<>();
        for (LegacyLiquidityTier item : items) {
            BatchedCashPositionRequest derived = BatchedCashPositionRequests.newBatchedCashPositionRequest(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignBatchedCashPositionRequest(BatchedCashPositionRequest item) {
        return ManualLiquiditySchedulePolicies.classifyManualLiquiditySchedule(item.netLoad());
    }
}
