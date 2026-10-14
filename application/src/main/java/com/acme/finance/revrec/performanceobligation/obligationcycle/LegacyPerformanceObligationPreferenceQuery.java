package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy performance obligation preferences. Empty fields match all. */
public record LegacyPerformanceObligationPreferenceQuery(
        String source,
        double minFloorValue,
        List<String> statuses,
        int limit) {
    public boolean matches(LegacyPerformanceObligationPreference item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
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

    public List<LegacyPerformanceObligationPreference> apply(List<LegacyPerformanceObligationPreference> items) {
        List<LegacyPerformanceObligationPreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
