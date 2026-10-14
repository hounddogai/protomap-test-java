package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects performance obligation quotas. Empty fields match all. */
public record PerformanceObligationQuotaQuery(String segment, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(PerformanceObligationQuota item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getEndsAt() < minEndsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PerformanceObligationQuota> apply(List<PerformanceObligationQuota> items) {
        List<PerformanceObligationQuota> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
