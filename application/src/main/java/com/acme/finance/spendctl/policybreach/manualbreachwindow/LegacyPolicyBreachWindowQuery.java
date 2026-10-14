package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy policy breach windows. Empty fields match all. */
public record LegacyPolicyBreachWindowQuery(String name, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(LegacyPolicyBreachWindow item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyPolicyBreachWindow> apply(List<LegacyPolicyBreachWindow> items) {
        List<LegacyPolicyBreachWindow> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
