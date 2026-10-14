package com.acme.finance.cashmgmt.pool.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient pool thresholds. Empty fields match all. */
public record LenientPoolThresholdQuery(String unit, int minVersion, List<String> statuses, int limit) {
    public boolean matches(LenientPoolThreshold item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientPoolThreshold> apply(List<LenientPoolThreshold> items) {
        List<LenientPoolThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
