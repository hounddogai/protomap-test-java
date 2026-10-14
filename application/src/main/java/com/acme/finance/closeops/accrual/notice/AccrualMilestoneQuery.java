package com.acme.finance.closeops.accrual.notice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects accrual milestones. Empty fields match all. */
public record AccrualMilestoneQuery(String segment, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(AccrualMilestone item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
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

    public List<AccrualMilestone> apply(List<AccrualMilestone> items) {
        List<AccrualMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
