package com.acme.finance.leasing.renewal.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default renewal assignments. Empty fields match all. */
public record DefaultRenewalAssignmentQuery(String country, double minCost, List<String> statuses, int limit) {
    public boolean matches(DefaultRenewalAssignment item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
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

    public List<DefaultRenewalAssignment> apply(List<DefaultRenewalAssignment> items) {
        List<DefaultRenewalAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
