package com.acme.finance.cashmgmt.liquidity.budget;

import com.acme.finance.cashmgmt.pool.quota.PoolBatchPolicies;
import com.acme.finance.cashmgmt.pool.quota.PoolQuota;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LiquidityBudgetFromQuotaBridge {
    private LiquidityBudgetFromQuotaBridge() {}

    public static Map<String, Double> summarizePoolQuotasForBudget(List<PoolQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PoolQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LiquidityBudget> deriveLiquidityBudgetsFromQuota(List<PoolQuota> items) {
        List<LiquidityBudget> out = new ArrayList<>();
        for (PoolQuota item : items) {
            LiquidityBudget derived = LiquidityBudgets.newLiquidityBudget(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double summarizeLiquidityBudget(LiquidityBudget item) {
        return PoolBatchPolicies.poolBatchWeight(1, true);
    }
}
