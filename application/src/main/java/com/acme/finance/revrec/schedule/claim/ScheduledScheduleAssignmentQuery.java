package com.acme.finance.revrec.schedule.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled schedule assignments. Empty fields match all. */
public record ScheduledScheduleAssignmentQuery(String source, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(ScheduledScheduleAssignment item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getCapacity() < minCapacity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledScheduleAssignment> apply(List<ScheduledScheduleAssignment> items) {
        List<ScheduledScheduleAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
