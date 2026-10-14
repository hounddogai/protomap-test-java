package com.acme.finance.revrec.performanceobligation.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects performance obligation preferences. Empty fields match all. */
public record PerformanceObligationPreferenceQuery(
        String category,
        int minUpdatedAt,
        List<String> statuses,
        int limit) {
    public boolean matches(PerformanceObligationPreference item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getUpdatedAt() < minUpdatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PerformanceObligationPreference> apply(List<PerformanceObligationPreference> items) {
        List<PerformanceObligationPreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
