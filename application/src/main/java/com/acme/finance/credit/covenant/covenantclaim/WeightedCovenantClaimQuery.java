package com.acme.finance.credit.covenant.covenantclaim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted covenant claims. Empty fields match all. */
public record WeightedCovenantClaimQuery(String title, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(WeightedCovenantClaim item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getEndsAt() < minEndsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedCovenantClaim> apply(List<WeightedCovenantClaim> items) {
        List<WeightedCovenantClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
