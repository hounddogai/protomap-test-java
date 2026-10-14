package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback remeasurement snapshots. Empty fields match all. */
public record FallbackRemeasurementSnapshotQuery(String country, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(FallbackRemeasurementSnapshot item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackRemeasurementSnapshot> apply(List<FallbackRemeasurementSnapshot> items) {
        List<FallbackRemeasurementSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
