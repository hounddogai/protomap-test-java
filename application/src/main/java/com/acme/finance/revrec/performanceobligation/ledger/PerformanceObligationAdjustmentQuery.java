package com.acme.finance.revrec.performanceobligation.ledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects performance obligation adjustments. Empty fields match all. */
public record PerformanceObligationAdjustmentQuery(String segment, double minBudget, List<String> statuses, int limit) {
    public boolean matches(PerformanceObligationAdjustment item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getBudget() < minBudget) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PerformanceObligationAdjustment> apply(List<PerformanceObligationAdjustment> items) {
        List<PerformanceObligationAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
