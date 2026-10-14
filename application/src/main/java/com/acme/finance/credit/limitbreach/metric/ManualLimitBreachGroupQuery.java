package com.acme.finance.credit.limitbreach.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual limit breach groups. Empty fields match all. */
public record ManualLimitBreachGroupQuery(String title, double minCost, List<String> statuses, int limit) {
    public boolean matches(ManualLimitBreachGroup item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getCost() < minCost) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualLimitBreachGroup> apply(List<ManualLimitBreachGroup> items) {
        List<ManualLimitBreachGroup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
