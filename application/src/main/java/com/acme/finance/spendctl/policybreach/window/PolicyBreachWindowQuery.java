package com.acme.finance.spendctl.policybreach.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects policy breach windows. Empty fields match all. */
public record PolicyBreachWindowQuery(String country, int minSequence, List<String> statuses, int limit) {
    public boolean matches(PolicyBreachWindow item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getSequence() < minSequence) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PolicyBreachWindow> apply(List<PolicyBreachWindow> items) {
        List<PolicyBreachWindow> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
