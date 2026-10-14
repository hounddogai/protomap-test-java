package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered liquidity budgets. Empty fields match all. */
public record TieredLiquidityBudgetQuery(String unit, int minVersion, List<String> statuses, int limit) {
    public boolean matches(TieredLiquidityBudget item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredLiquidityBudget> apply(List<TieredLiquidityBudget> items) {
        List<TieredLiquidityBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
