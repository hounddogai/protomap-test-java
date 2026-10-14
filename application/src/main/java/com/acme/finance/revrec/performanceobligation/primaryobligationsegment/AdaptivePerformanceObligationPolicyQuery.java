package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive performance obligation policies. Empty fields match all. */
public record AdaptivePerformanceObligationPolicyQuery(
        String unit,
        double minThreshold,
        List<String> statuses,
        int limit) {
    public boolean matches(AdaptivePerformanceObligationPolicy item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getThreshold() < minThreshold) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptivePerformanceObligationPolicy> apply(List<AdaptivePerformanceObligationPolicy> items) {
        List<AdaptivePerformanceObligationPolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
