package com.acme.finance.leasing.renewal.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling renewal milestones. Empty fields match all. */
public record RollingRenewalMilestoneQuery(String name, int minDurationMinutes, List<String> statuses, int limit) {
    public boolean matches(RollingRenewalMilestone item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<RollingRenewalMilestone> apply(List<RollingRenewalMilestone> items) {
        List<RollingRenewalMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
