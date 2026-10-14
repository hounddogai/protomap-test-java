package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects spend limit milestones. Empty fields match all. */
public record SpendLimitMilestoneQuery(String label, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(SpendLimitMilestone item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SpendLimitMilestone> apply(List<SpendLimitMilestone> items) {
        List<SpendLimitMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
