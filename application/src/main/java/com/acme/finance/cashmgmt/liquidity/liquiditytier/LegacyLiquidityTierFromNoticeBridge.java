package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import com.acme.finance.cashmgmt.pool.entry.TieredPoolNotice;
import com.acme.finance.cashmgmt.pool.entry.TieredPoolNoticePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyLiquidityTierFromNoticeBridge {
    private LegacyLiquidityTierFromNoticeBridge() {}

    public static Map<String, Double> summarizeTieredPoolNoticesForTier(List<TieredPoolNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredPoolNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyLiquidityTier> deriveLegacyLiquidityTiersFromNotice(List<TieredPoolNotice> items) {
        List<LegacyLiquidityTier> out = new ArrayList<>();
        for (TieredPoolNotice item : items) {
            LegacyLiquidityTier derived = LegacyLiquidityTiers.newLegacyLiquidityTier(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double classifyLegacyLiquidityTier(LegacyLiquidityTier item) {
        return TieredPoolNoticePolicies.tieredPoolNoticeWeight(7, true);
    }
}
