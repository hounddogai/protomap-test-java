package com.acme.finance.revrec.performanceobligation.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects performance obligation metrics. Empty fields match all. */
public record PerformanceObligationMetricQuery(String title, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(PerformanceObligationMetric item) {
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

    public List<PerformanceObligationMetric> apply(List<PerformanceObligationMetric> items) {
        List<PerformanceObligationMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
