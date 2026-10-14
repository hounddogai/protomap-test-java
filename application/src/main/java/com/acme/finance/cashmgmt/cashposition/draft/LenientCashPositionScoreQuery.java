package com.acme.finance.cashmgmt.cashposition.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient cash position scores. Empty fields match all. */
public record LenientCashPositionScoreQuery(String title, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(LenientCashPositionScore item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientCashPositionScore> apply(List<LenientCashPositionScore> items) {
        List<LenientCashPositionScore> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
