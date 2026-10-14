package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict limit breach estimates. Empty fields match all. */
public record StrictLimitBreachEstimateQuery(String title, double minExposure, List<String> statuses, int limit) {
    public boolean matches(StrictLimitBreachEstimate item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<StrictLimitBreachEstimate> apply(List<StrictLimitBreachEstimate> items) {
        List<StrictLimitBreachEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
