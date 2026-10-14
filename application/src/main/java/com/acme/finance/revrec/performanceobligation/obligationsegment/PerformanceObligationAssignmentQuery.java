package com.acme.finance.revrec.performanceobligation.obligationsegment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects performance obligation assignments. Empty fields match all. */
public record PerformanceObligationAssignmentQuery(String locale, int minUpdatedAt, List<String> statuses, int limit) {
    public boolean matches(PerformanceObligationAssignment item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getUpdatedAt() < minUpdatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PerformanceObligationAssignment> apply(List<PerformanceObligationAssignment> items) {
        List<PerformanceObligationAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
