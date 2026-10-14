package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending driver rules. Empty fields match all. */
public record PendingDriverRuleQuery(String country, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(PendingDriverRule item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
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

    public List<PendingDriverRule> apply(List<PendingDriverRule> items) {
        List<PendingDriverRule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
