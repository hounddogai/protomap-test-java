package com.acme.finance.fpna.driver.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global driver milestones. Empty fields match all. */
public record GlobalDriverMilestoneQuery(String label, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(GlobalDriverMilestone item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getAttempts() < minAttempts) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalDriverMilestone> apply(List<GlobalDriverMilestone> items) {
        List<GlobalDriverMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
