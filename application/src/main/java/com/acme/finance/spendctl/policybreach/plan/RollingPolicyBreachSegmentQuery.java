package com.acme.finance.spendctl.policybreach.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling policy breach segments. Empty fields match all. */
public record RollingPolicyBreachSegmentQuery(String country, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(RollingPolicyBreachSegment item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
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

    public List<RollingPolicyBreachSegment> apply(List<RollingPolicyBreachSegment> items) {
        List<RollingPolicyBreachSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
