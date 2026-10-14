package com.acme.finance.cashmgmt.cashposition.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects cash position bundles. Empty fields match all. */
public record CashPositionBundleQuery(String name, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(CashPositionBundle item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getEndsAt() < minEndsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CashPositionBundle> apply(List<CashPositionBundle> items) {
        List<CashPositionBundle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
