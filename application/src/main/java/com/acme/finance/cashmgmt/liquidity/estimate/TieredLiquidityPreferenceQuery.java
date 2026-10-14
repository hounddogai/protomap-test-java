package com.acme.finance.cashmgmt.liquidity.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered liquidity preferences. Empty fields match all. */
public record TieredLiquidityPreferenceQuery(String locale, double minScore, List<String> statuses, int limit) {
    public boolean matches(TieredLiquidityPreference item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredLiquidityPreference> apply(List<TieredLiquidityPreference> items) {
        List<TieredLiquidityPreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
