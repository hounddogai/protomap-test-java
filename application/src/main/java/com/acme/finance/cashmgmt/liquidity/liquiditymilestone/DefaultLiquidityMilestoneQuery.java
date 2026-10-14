package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default liquidity milestones. Empty fields match all. */
public record DefaultLiquidityMilestoneQuery(String name, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(DefaultLiquidityMilestone item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultLiquidityMilestone> apply(List<DefaultLiquidityMilestone> items) {
        List<DefaultLiquidityMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
