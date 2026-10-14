package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects performance obligation plans. Empty fields match all. */
public record PerformanceObligationPlanQuery(String label, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(PerformanceObligationPlan item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getMaximum() < minMaximum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PerformanceObligationPlan> apply(List<PerformanceObligationPlan> items) {
        List<PerformanceObligationPlan> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
