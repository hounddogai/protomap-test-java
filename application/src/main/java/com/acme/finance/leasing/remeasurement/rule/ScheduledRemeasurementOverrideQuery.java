package com.acme.finance.leasing.remeasurement.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled remeasurement overrides. Empty fields match all. */
public record ScheduledRemeasurementOverrideQuery(
        String country,
        double minInterestRate,
        List<String> statuses,
        int limit) {
    public boolean matches(ScheduledRemeasurementOverride item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledRemeasurementOverride> apply(List<ScheduledRemeasurementOverride> items) {
        List<ScheduledRemeasurementOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
