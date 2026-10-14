package com.acme.finance.cashmgmt.cashposition.exception;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects cash position adjustments. Empty fields match all. */
public record CashPositionAdjustmentQuery(String segment, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(CashPositionAdjustment item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CashPositionAdjustment> apply(List<CashPositionAdjustment> items) {
        List<CashPositionAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
