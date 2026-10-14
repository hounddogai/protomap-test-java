package com.acme.finance.cashmgmt.cashposition.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending cash position bundles. Empty fields match all. */
public record PendingCashPositionBundleQuery(String title, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(PendingCashPositionBundle item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingCashPositionBundle> apply(List<PendingCashPositionBundle> items) {
        List<PendingCashPositionBundle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
