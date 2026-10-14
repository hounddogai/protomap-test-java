package com.acme.finance.credit.limitbreach.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling limit breach milestones. Empty fields match all. */
public record RollingLimitBreachMilestoneQuery(String title, int minBatchSize, List<String> statuses, int limit) {
    public boolean matches(RollingLimitBreachMilestone item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getBatchSize() < minBatchSize) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingLimitBreachMilestone> apply(List<RollingLimitBreachMilestone> items) {
        List<RollingLimitBreachMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
