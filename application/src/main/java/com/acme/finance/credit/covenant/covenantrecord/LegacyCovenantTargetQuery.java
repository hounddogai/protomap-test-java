package com.acme.finance.credit.covenant.covenantrecord;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy covenant targets. Empty fields match all. */
public record LegacyCovenantTargetQuery(String country, int minRetries, List<String> statuses, int limit) {
    public boolean matches(LegacyCovenantTarget item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyCovenantTarget> apply(List<LegacyCovenantTarget> items) {
        List<LegacyCovenantTarget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
