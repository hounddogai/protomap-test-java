package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched performance obligation targets. Empty fields match all. */
public record BatchedPerformanceObligationTargetQuery(
        String label,
        int minWindowDays,
        List<String> statuses,
        int limit) {
    public boolean matches(BatchedPerformanceObligationTarget item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getWindowDays() < minWindowDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedPerformanceObligationTarget> apply(List<BatchedPerformanceObligationTarget> items) {
        List<BatchedPerformanceObligationTarget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
