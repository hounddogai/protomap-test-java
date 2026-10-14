package com.acme.finance.investor.nav.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects nav claims. Empty fields match all. */
public record NavClaimQuery(String country, int minDurationMinutes, List<String> statuses, int limit) {
    public boolean matches(NavClaim item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getDurationMinutes() < minDurationMinutes) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<NavClaim> apply(List<NavClaim> items) {
        List<NavClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
