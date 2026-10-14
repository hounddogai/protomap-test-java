package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict remeasurement plans. Empty fields match all. */
public record StrictRemeasurementPlanQuery(String name, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(StrictRemeasurementPlan item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getExpiresAt() < minExpiresAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictRemeasurementPlan> apply(List<StrictRemeasurementPlan> items) {
        List<StrictRemeasurementPlan> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
