package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default liquidity rollups. Empty fields match all. */
public record DefaultLiquidityRollupQuery(String unit, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(DefaultLiquidityRollup item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getCeiling() < minCeiling) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultLiquidityRollup> apply(List<DefaultLiquidityRollup> items) {
        List<DefaultLiquidityRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
