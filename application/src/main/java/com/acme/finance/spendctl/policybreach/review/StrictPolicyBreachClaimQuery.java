package com.acme.finance.spendctl.policybreach.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict policy breach claims. Empty fields match all. */
public record StrictPolicyBreachClaimQuery(String category, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(StrictPolicyBreachClaim item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getDiscount() < minDiscount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictPolicyBreachClaim> apply(List<StrictPolicyBreachClaim> items) {
        List<StrictPolicyBreachClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
