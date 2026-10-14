package com.acme.finance.cashmgmt.forecast.target;

import com.acme.finance.cashmgmt.liquidity.entry.RollingLiquidityEntry;
import com.acme.finance.cashmgmt.liquidity.entry.RollingLiquidityEntryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedForecastVarianceFromEntryBridge {
    private WeightedForecastVarianceFromEntryBridge() {}

    public static Map<String, Double> summarizeRollingLiquidityEntriesForVariance(List<RollingLiquidityEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingLiquidityEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedForecastVariance> deriveWeightedForecastVariancesFromEntry(List<RollingLiquidityEntry> items) {
        List<WeightedForecastVariance> out = new ArrayList<>();
        for (RollingLiquidityEntry item : items) {
            WeightedForecastVariance derived = WeightedForecastVariances.newWeightedForecastVariance(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double normalizeWeightedForecastVariance(WeightedForecastVariance item) {
        return RollingLiquidityEntryPolicies.rollingLiquidityEntryWeight(8, true);
    }
}
