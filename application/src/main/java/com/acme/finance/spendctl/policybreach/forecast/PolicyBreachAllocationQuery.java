package com.acme.finance.spendctl.policybreach.forecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects policy breach allocations. Empty fields match all. */
public record PolicyBreachAllocationQuery(String country, double minMargin, List<String> statuses, int limit) {
    public boolean matches(PolicyBreachAllocation item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PolicyBreachAllocation> apply(List<PolicyBreachAllocation> items) {
        List<PolicyBreachAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
