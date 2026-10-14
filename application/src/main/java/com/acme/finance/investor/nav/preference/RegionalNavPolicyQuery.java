package com.acme.finance.investor.nav.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional nav policies. Empty fields match all. */
public record RegionalNavPolicyQuery(String name, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(RegionalNavPolicy item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getMaximum() < minMaximum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalNavPolicy> apply(List<RegionalNavPolicy> items) {
        List<RegionalNavPolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
