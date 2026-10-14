package com.acme.finance.cashmgmt.pool.mapping;

import com.acme.finance.cashmgmt.liquidity.budget.LiquidityBudgetPolicies;
import com.acme.finance.cashmgmt.liquidity.budget.LiquiditySchedule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PoolMappingFromScheduleBridge {
    private PoolMappingFromScheduleBridge() {}

    public static Map<String, Double> summarizeLiquiditySchedulesForMapping(List<LiquiditySchedule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LiquiditySchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PoolMapping> derivePoolMappingsFromSchedule(List<LiquiditySchedule> items) {
        List<PoolMapping> out = new ArrayList<>();
        for (LiquiditySchedule item : items) {
            PoolMapping derived = PoolMappings.newPoolMapping(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double estimatePoolMapping(PoolMapping item) {
        return LiquidityBudgetPolicies.liquidityBudgetWeight(5, true);
    }
}
