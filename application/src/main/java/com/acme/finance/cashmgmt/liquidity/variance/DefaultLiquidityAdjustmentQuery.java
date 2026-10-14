package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default liquidity adjustments. Empty fields match all. */
public record DefaultLiquidityAdjustmentQuery(String title, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(DefaultLiquidityAdjustment item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultLiquidityAdjustment> apply(List<DefaultLiquidityAdjustment> items) {
        List<DefaultLiquidityAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
