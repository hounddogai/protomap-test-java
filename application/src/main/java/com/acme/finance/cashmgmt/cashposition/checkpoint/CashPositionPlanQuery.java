package com.acme.finance.cashmgmt.cashposition.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects cash position plans. Empty fields match all. */
public record CashPositionPlanQuery(String locale, int minLimit, List<String> statuses, int limit) {
    public boolean matches(CashPositionPlan item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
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

    public List<CashPositionPlan> apply(List<CashPositionPlan> items) {
        List<CashPositionPlan> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
