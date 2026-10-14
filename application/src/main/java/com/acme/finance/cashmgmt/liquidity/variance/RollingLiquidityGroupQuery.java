package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling liquidity groups. Empty fields match all. */
public record RollingLiquidityGroupQuery(String category, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(RollingLiquidityGroup item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getCapacity() < minCapacity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingLiquidityGroup> apply(List<RollingLiquidityGroup> items) {
        List<RollingLiquidityGroup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
