package com.acme.finance.leasing.lease.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global lease milestones. Empty fields match all. */
public record GlobalLeaseMilestoneQuery(String label, int minDurationMinutes, List<String> statuses, int limit) {
    public boolean matches(GlobalLeaseMilestone item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getDurationMinutes() < minDurationMinutes) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalLeaseMilestone> apply(List<GlobalLeaseMilestone> items) {
        List<GlobalLeaseMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
