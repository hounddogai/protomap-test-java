package com.acme.finance.fpna.scenario.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling scenario milestones. Empty fields match all. */
public record RollingScenarioMilestoneQuery(String locale, double minBudget, List<String> statuses, int limit) {
    public boolean matches(RollingScenarioMilestone item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getBudget() < minBudget) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingScenarioMilestone> apply(List<RollingScenarioMilestone> items) {
        List<RollingScenarioMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
