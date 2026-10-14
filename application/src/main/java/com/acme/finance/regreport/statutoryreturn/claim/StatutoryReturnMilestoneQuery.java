package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects statutory return milestones. Empty fields match all. */
public record StatutoryReturnMilestoneQuery(String name, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(StatutoryReturnMilestone item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getExpiresAt() < minExpiresAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StatutoryReturnMilestone> apply(List<StatutoryReturnMilestone> items) {
        List<StatutoryReturnMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
