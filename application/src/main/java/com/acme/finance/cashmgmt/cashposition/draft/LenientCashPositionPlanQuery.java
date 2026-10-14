package com.acme.finance.cashmgmt.cashposition.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient cash position plans. Empty fields match all. */
public record LenientCashPositionPlanQuery(String unit, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(LenientCashPositionPlan item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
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

    public List<LenientCashPositionPlan> apply(List<LenientCashPositionPlan> items) {
        List<LenientCashPositionPlan> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
