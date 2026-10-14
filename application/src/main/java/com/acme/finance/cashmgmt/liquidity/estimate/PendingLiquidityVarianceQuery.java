package com.acme.finance.cashmgmt.liquidity.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending liquidity variances. Empty fields match all. */
public record PendingLiquidityVarianceQuery(String label, double minWeight, List<String> statuses, int limit) {
    public boolean matches(PendingLiquidityVariance item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getWeight() < minWeight) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingLiquidityVariance> apply(List<PendingLiquidityVariance> items) {
        List<PendingLiquidityVariance> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
