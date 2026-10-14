package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback performance obligation groups. Empty fields match all. */
public record FallbackPerformanceObligationGroupQuery(String unit, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(FallbackPerformanceObligationGroup item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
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

    public List<FallbackPerformanceObligationGroup> apply(List<FallbackPerformanceObligationGroup> items) {
        List<FallbackPerformanceObligationGroup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
