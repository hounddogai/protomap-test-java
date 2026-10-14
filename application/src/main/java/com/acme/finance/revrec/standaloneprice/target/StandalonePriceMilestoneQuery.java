package com.acme.finance.revrec.standaloneprice.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects standalone price milestones. Empty fields match all. */
public record StandalonePriceMilestoneQuery(String title, double minBudget, List<String> statuses, int limit) {
    public boolean matches(StandalonePriceMilestone item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<StandalonePriceMilestone> apply(List<StandalonePriceMilestone> items) {
        List<StandalonePriceMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
