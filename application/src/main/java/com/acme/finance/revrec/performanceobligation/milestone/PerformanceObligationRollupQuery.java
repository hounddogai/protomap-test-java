package com.acme.finance.revrec.performanceobligation.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects performance obligation rollups. Empty fields match all. */
public record PerformanceObligationRollupQuery(String unit, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(PerformanceObligationRollup item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getFloorValue() < minFloorValue) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PerformanceObligationRollup> apply(List<PerformanceObligationRollup> items) {
        List<PerformanceObligationRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
