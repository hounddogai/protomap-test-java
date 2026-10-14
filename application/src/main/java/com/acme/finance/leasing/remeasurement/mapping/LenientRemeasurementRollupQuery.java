package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient remeasurement rollups. Empty fields match all. */
public record LenientRemeasurementRollupQuery(String label, int minUpdatedAt, List<String> statuses, int limit) {
    public boolean matches(LenientRemeasurementRollup item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<LenientRemeasurementRollup> apply(List<LenientRemeasurementRollup> items) {
        List<LenientRemeasurementRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
