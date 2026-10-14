package com.acme.finance.investor.nav.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects nav exceptions. Empty fields match all. */
public record NavExceptionQuery(String country, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(NavException item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getDiscount() < minDiscount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<NavException> apply(List<NavException> items) {
        List<NavException> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
