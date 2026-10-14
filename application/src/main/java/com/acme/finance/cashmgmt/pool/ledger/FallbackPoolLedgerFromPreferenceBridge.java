package com.acme.finance.cashmgmt.pool.ledger;

import com.acme.finance.cashmgmt.liquidity.estimate.TieredLiquidityPreference;
import com.acme.finance.cashmgmt.liquidity.estimate.TieredLiquidityPreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackPoolLedgerFromPreferenceBridge {
    private FallbackPoolLedgerFromPreferenceBridge() {}

    public static Map<String, Double> summarizeTieredLiquidityPreferencesForLedger(List<TieredLiquidityPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredLiquidityPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackPoolLedger> deriveFallbackPoolLedgersFromPreference(List<TieredLiquidityPreference> items) {
        List<FallbackPoolLedger> out = new ArrayList<>();
        for (TieredLiquidityPreference item : items) {
            FallbackPoolLedger derived = FallbackPoolLedgers.newFallbackPoolLedger(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyFallbackPoolLedger(FallbackPoolLedger item) {
        return TieredLiquidityPreferencePolicies.classifyTieredLiquidityPreference(item.weightedExposure());
    }
}
