package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy liquidity allocations. Empty fields match all. */
public record LegacyLiquidityAllocationQuery(String title, double minCost, List<String> statuses, int limit) {
    public boolean matches(LegacyLiquidityAllocation item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getCost() < minCost) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyLiquidityAllocation> apply(List<LegacyLiquidityAllocation> items) {
        List<LegacyLiquidityAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
