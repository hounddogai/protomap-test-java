package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects right of use milestones. Empty fields match all. */
public record RightOfUseMilestoneQuery(String title, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(RightOfUseMilestone item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getGraceDays() < minGraceDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RightOfUseMilestone> apply(List<RightOfUseMilestone> items) {
        List<RightOfUseMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
