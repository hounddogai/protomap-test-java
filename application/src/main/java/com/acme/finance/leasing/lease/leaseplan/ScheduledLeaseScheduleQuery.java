package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled lease schedules. Empty fields match all. */
public record ScheduledLeaseScheduleQuery(String category, double minWeight, List<String> statuses, int limit) {
    public boolean matches(ScheduledLeaseSchedule item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getWeight() < minWeight) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledLeaseSchedule> apply(List<ScheduledLeaseSchedule> items) {
        List<ScheduledLeaseSchedule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
