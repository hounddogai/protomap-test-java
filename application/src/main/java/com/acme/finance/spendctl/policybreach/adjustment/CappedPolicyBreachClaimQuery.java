package com.acme.finance.spendctl.policybreach.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped policy breach claims. Empty fields match all. */
public record CappedPolicyBreachClaimQuery(String title, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(CappedPolicyBreachClaim item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getGraceDays() < minGraceDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedPolicyBreachClaim> apply(List<CappedPolicyBreachClaim> items) {
        List<CappedPolicyBreachClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
