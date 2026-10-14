package com.acme.finance.leasing.remeasurement.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects remeasurement rules. Empty fields match all. */
public record RemeasurementRuleQuery(String country, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(RemeasurementRule item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getAttempts() < minAttempts) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RemeasurementRule> apply(List<RemeasurementRule> items) {
        List<RemeasurementRule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
