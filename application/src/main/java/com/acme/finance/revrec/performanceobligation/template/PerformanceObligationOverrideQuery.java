package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects performance obligation overrides. Empty fields match all. */
public record PerformanceObligationOverrideQuery(String region, double minCost, List<String> statuses, int limit) {
    public boolean matches(PerformanceObligationOverride item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getCost() < minCost) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PerformanceObligationOverride> apply(List<PerformanceObligationOverride> items) {
        List<PerformanceObligationOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
