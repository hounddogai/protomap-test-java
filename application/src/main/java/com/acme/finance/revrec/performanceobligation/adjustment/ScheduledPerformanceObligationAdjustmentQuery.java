package com.acme.finance.revrec.performanceobligation.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled performance obligation adjustments. Empty fields match all. */
public record ScheduledPerformanceObligationAdjustmentQuery(
        String category,
        int minTenorDays,
        List<String> statuses,
        int limit) {
    public boolean matches(ScheduledPerformanceObligationAdjustment item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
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

    public List<ScheduledPerformanceObligationAdjustment> apply(List<ScheduledPerformanceObligationAdjustment> items) {
        List<ScheduledPerformanceObligationAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
