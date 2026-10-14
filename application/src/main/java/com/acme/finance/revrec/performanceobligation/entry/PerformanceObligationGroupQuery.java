package com.acme.finance.revrec.performanceobligation.entry;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects performance obligation groups. Empty fields match all. */
public record PerformanceObligationGroupQuery(String segment, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(PerformanceObligationGroup item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PerformanceObligationGroup> apply(List<PerformanceObligationGroup> items) {
        List<PerformanceObligationGroup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
