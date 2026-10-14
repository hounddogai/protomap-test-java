package com.acme.finance.revrec.schedule.schedulenotice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default schedule milestones. Empty fields match all. */
public record DefaultScheduleMilestoneQuery(String category, int minStartsAt, List<String> statuses, int limit) {
    public boolean matches(DefaultScheduleMilestone item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getStartsAt() < minStartsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultScheduleMilestone> apply(List<DefaultScheduleMilestone> items) {
        List<DefaultScheduleMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
