package com.acme.finance.cashmgmt.liquidity.quota;

import com.acme.finance.cashmgmt.sweep.bundle.SweepBundlePolicies;
import com.acme.finance.cashmgmt.sweep.bundle.TieredSweepForecast;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LiquidityEntryFromForecastBridge {
    private LiquidityEntryFromForecastBridge() {}

    public static Map<String, Double> summarizeTieredSweepForecastsForEntry(List<TieredSweepForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredSweepForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<LiquidityEntry> deriveLiquidityEntriesFromForecast(List<TieredSweepForecast> items) {
        List<LiquidityEntry> out = new ArrayList<>();
        for (TieredSweepForecast item : items) {
            LiquidityEntry derived = LiquidityEntries.newLiquidityEntry(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleLiquidityEntry(LiquidityEntry item) {
        return SweepBundlePolicies.normalizeSweepBundleCode(item.getCode());
    }
}
