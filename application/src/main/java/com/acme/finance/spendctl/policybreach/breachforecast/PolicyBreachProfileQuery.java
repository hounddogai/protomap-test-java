package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects policy breach profiles. Empty fields match all. */
public record PolicyBreachProfileQuery(String locale, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(PolicyBreachProfile item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PolicyBreachProfile> apply(List<PolicyBreachProfile> items) {
        List<PolicyBreachProfile> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
