package com.acme.finance.cashmgmt.liquidity.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects liquidity drafts. Empty fields match all. */
public record LiquidityDraftQuery(String category, double minScore, List<String> statuses, int limit) {
    public boolean matches(LiquidityDraft item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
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

    public List<LiquidityDraft> apply(List<LiquidityDraft> items) {
        List<LiquidityDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
