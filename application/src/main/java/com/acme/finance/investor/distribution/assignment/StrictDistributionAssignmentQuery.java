package com.acme.finance.investor.distribution.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict distribution assignments. Empty fields match all. */
public record StrictDistributionAssignmentQuery(String country, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(StrictDistributionAssignment item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getTaxRate() < minTaxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictDistributionAssignment> apply(List<StrictDistributionAssignment> items) {
        List<StrictDistributionAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
