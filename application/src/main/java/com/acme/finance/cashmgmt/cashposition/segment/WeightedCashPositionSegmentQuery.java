package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted cash position segments. Empty fields match all. */
public record WeightedCashPositionSegmentQuery(String name, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(WeightedCashPositionSegment item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedCashPositionSegment> apply(List<WeightedCashPositionSegment> items) {
        List<WeightedCashPositionSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
