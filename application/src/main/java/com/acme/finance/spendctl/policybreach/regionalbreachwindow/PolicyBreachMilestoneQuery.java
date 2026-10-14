package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects policy breach milestones. Empty fields match all. */
public record PolicyBreachMilestoneQuery(String unit, double minThreshold, List<String> statuses, int limit) {
    public boolean matches(PolicyBreachMilestone item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getThreshold() < minThreshold) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PolicyBreachMilestone> apply(List<PolicyBreachMilestone> items) {
        List<PolicyBreachMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
