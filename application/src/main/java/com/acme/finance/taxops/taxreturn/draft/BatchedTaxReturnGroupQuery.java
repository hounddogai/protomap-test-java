package com.acme.finance.taxops.taxreturn.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched tax return groups. Empty fields match all. */
public record BatchedTaxReturnGroupQuery(String country, double minCost, List<String> statuses, int limit) {
    public boolean matches(BatchedTaxReturnGroup item) {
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

    public List<BatchedTaxReturnGroup> apply(List<BatchedTaxReturnGroup> items) {
        List<BatchedTaxReturnGroup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
