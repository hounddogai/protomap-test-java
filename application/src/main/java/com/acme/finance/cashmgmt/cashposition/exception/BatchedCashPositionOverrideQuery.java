package com.acme.finance.cashmgmt.cashposition.exception;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched cash position overrides. Empty fields match all. */
public record BatchedCashPositionOverrideQuery(String segment, double minExposure, List<String> statuses, int limit) {
    public boolean matches(BatchedCashPositionOverride item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getExposure() < minExposure) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedCashPositionOverride> apply(List<BatchedCashPositionOverride> items) {
        List<BatchedCashPositionOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
