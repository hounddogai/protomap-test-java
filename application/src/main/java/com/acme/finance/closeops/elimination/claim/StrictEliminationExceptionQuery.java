package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict elimination exceptions. Empty fields match all. */
public record StrictEliminationExceptionQuery(String region, double minAmount, List<String> statuses, int limit) {
    public boolean matches(StrictEliminationException item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getAmount() < minAmount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictEliminationException> apply(List<StrictEliminationException> items) {
        List<StrictEliminationException> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
