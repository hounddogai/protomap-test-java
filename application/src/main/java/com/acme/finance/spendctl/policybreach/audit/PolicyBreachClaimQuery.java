package com.acme.finance.spendctl.policybreach.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects policy breach claims. Empty fields match all. */
public record PolicyBreachClaimQuery(String region, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(PolicyBreachClaim item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getExpiresAt() < minExpiresAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PolicyBreachClaim> apply(List<PolicyBreachClaim> items) {
        List<PolicyBreachClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
