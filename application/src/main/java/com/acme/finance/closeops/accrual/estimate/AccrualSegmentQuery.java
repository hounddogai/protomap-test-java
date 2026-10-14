package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects accrual segments. Empty fields match all. */
public record AccrualSegmentQuery(String name, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(AccrualSegment item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AccrualSegment> apply(List<AccrualSegment> items) {
        List<AccrualSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
