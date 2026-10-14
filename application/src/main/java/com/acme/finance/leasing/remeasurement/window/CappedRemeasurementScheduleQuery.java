package com.acme.finance.leasing.remeasurement.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped remeasurement schedules. Empty fields match all. */
public record CappedRemeasurementScheduleQuery(String title, int minVersion, List<String> statuses, int limit) {
    public boolean matches(CappedRemeasurementSchedule item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<CappedRemeasurementSchedule> apply(List<CappedRemeasurementSchedule> items) {
        List<CappedRemeasurementSchedule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
