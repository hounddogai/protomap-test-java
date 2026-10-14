package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal liquidity drafts. Empty fields match all. */
public record SeasonalLiquidityDraftQuery(String source, int minRetries, List<String> statuses, int limit) {
    public boolean matches(SeasonalLiquidityDraft item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalLiquidityDraft> apply(List<SeasonalLiquidityDraft> items) {
        List<SeasonalLiquidityDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
