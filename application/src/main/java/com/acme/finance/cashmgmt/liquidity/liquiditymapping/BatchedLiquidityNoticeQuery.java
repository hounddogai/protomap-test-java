package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched liquidity notices. Empty fields match all. */
public record BatchedLiquidityNoticeQuery(String channel, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(BatchedLiquidityNotice item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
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

    public List<BatchedLiquidityNotice> apply(List<BatchedLiquidityNotice> items) {
        List<BatchedLiquidityNotice> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
