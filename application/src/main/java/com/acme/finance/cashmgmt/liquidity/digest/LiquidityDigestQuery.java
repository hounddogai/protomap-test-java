package com.acme.finance.cashmgmt.liquidity.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects liquidity digests. Empty fields match all. */
public record LiquidityDigestQuery(String region, int minLimit, List<String> statuses, int limit) {
    public boolean matches(LiquidityDigest item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LiquidityDigest> apply(List<LiquidityDigest> items) {
        List<LiquidityDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
