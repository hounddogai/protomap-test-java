package com.acme.finance.cashmgmt.liquidity.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped liquidity rollups. Empty fields match all. */
public record CappedLiquidityRollupQuery(String label, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(CappedLiquidityRollup item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getMaximum() < minMaximum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedLiquidityRollup> apply(List<CappedLiquidityRollup> items) {
        List<CappedLiquidityRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
