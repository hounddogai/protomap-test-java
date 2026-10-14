package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient remeasurement windows. Empty fields match all. */
public record LenientRemeasurementWindowQuery(String channel, int minRevision, List<String> statuses, int limit) {
    public boolean matches(LenientRemeasurementWindow item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientRemeasurementWindow> apply(List<LenientRemeasurementWindow> items) {
        List<LenientRemeasurementWindow> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
