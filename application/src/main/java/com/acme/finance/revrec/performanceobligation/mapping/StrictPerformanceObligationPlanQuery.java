package com.acme.finance.revrec.performanceobligation.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict performance obligation plans. Empty fields match all. */
public record StrictPerformanceObligationPlanQuery(String unit, double minFxRate, List<String> statuses, int limit) {
    public boolean matches(StrictPerformanceObligationPlan item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getFxRate() < minFxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictPerformanceObligationPlan> apply(List<StrictPerformanceObligationPlan> items) {
        List<StrictPerformanceObligationPlan> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
