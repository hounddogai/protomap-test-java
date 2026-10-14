package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects performance obligation policies. Empty fields match all. */
public record PerformanceObligationPolicyQuery(String name, double minBudget, List<String> statuses, int limit) {
    public boolean matches(PerformanceObligationPolicy item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getBudget() < minBudget) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PerformanceObligationPolicy> apply(List<PerformanceObligationPolicy> items) {
        List<PerformanceObligationPolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
