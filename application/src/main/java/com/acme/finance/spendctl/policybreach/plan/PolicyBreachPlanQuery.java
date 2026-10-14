package com.acme.finance.spendctl.policybreach.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects policy breach plans. Empty fields match all. */
public record PolicyBreachPlanQuery(String name, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(PolicyBreachPlan item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getWindowDays() < minWindowDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PolicyBreachPlan> apply(List<PolicyBreachPlan> items) {
        List<PolicyBreachPlan> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
