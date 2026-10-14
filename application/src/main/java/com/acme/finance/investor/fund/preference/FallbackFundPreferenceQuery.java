package com.acme.finance.investor.fund.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback fund preferences. Empty fields match all. */
public record FallbackFundPreferenceQuery(String label, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(FallbackFundPreference item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getCapacity() < minCapacity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackFundPreference> apply(List<FallbackFundPreference> items) {
        List<FallbackFundPreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
