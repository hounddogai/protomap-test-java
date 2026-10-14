package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global pool milestones. Empty fields match all. */
public record GlobalPoolMilestoneQuery(String label, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(GlobalPoolMilestone item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalPoolMilestone> apply(List<GlobalPoolMilestone> items) {
        List<GlobalPoolMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
