package com.acme.finance.closeops.periodclose.closewindow;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects period close milestones. Empty fields match all. */
public record PeriodCloseMilestoneQuery(String source, int minRevision, List<String> statuses, int limit) {
    public boolean matches(PeriodCloseMilestone item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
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

    public List<PeriodCloseMilestone> apply(List<PeriodCloseMilestone> items) {
        List<PeriodCloseMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
