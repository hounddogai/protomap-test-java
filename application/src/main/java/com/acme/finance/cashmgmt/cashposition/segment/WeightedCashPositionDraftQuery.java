package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted cash position drafts. Empty fields match all. */
public record WeightedCashPositionDraftQuery(String name, int minStartsAt, List<String> statuses, int limit) {
    public boolean matches(WeightedCashPositionDraft item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getStartsAt() < minStartsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedCashPositionDraft> apply(List<WeightedCashPositionDraft> items) {
        List<WeightedCashPositionDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
