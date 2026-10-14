package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects policy breach tiers. Empty fields match all. */
public record PolicyBreachTierQuery(String country, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(PolicyBreachTier item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PolicyBreachTier> apply(List<PolicyBreachTier> items) {
        List<PolicyBreachTier> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
