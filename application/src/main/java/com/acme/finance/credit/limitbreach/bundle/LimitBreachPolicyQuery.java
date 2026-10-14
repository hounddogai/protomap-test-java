package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects limit breach policies. Empty fields match all. */
public record LimitBreachPolicyQuery(String label, double minExposure, List<String> statuses, int limit) {
    public boolean matches(LimitBreachPolicy item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getExposure() < minExposure) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LimitBreachPolicy> apply(List<LimitBreachPolicy> items) {
        List<LimitBreachPolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
