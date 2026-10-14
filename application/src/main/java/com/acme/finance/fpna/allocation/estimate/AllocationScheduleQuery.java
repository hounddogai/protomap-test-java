package com.acme.finance.fpna.allocation.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects allocation schedules. Empty fields match all. */
public record AllocationScheduleQuery(String label, int minRetries, List<String> statuses, int limit) {
    public boolean matches(AllocationSchedule item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AllocationSchedule> apply(List<AllocationSchedule> items) {
        List<AllocationSchedule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
