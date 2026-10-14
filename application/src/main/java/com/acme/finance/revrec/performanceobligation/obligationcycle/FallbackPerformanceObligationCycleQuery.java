package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback performance obligation cycles. Empty fields match all. */
public record FallbackPerformanceObligationCycleQuery(String title, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(FallbackPerformanceObligationCycle item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<FallbackPerformanceObligationCycle> apply(List<FallbackPerformanceObligationCycle> items) {
        List<FallbackPerformanceObligationCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
