package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal pool thresholds. Empty fields match all. */
public record SeasonalPoolThresholdQuery(String unit, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(SeasonalPoolThreshold item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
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

    public List<SeasonalPoolThreshold> apply(List<SeasonalPoolThreshold> items) {
        List<SeasonalPoolThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
