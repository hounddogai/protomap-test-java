package com.acme.finance.cashmgmt.cashposition.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient cash position targets. Empty fields match all. */
public record LenientCashPositionTargetQuery(String label, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(LenientCashPositionTarget item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getCapacity() < minCapacity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientCashPositionTarget> apply(List<LenientCashPositionTarget> items) {
        List<LenientCashPositionTarget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
