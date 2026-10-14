package com.acme.finance.revrec.performanceobligation.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling performance obligation thresholds. Empty fields match all. */
public record RollingPerformanceObligationThresholdQuery(
        String label,
        double minDiscount,
        List<String> statuses,
        int limit) {
    public boolean matches(RollingPerformanceObligationThreshold item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getDiscount() < minDiscount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingPerformanceObligationThreshold> apply(List<RollingPerformanceObligationThreshold> items) {
        List<RollingPerformanceObligationThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
