package com.acme.finance.leasing.remeasurement.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling remeasurement plans. Empty fields match all. */
public record RollingRemeasurementPlanQuery(String title, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(RollingRemeasurementPlan item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getGraceDays() < minGraceDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingRemeasurementPlan> apply(List<RollingRemeasurementPlan> items) {
        List<RollingRemeasurementPlan> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
