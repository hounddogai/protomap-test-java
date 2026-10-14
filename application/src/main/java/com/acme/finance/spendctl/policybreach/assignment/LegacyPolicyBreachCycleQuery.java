package com.acme.finance.spendctl.policybreach.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy policy breach cycles. Empty fields match all. */
public record LegacyPolicyBreachCycleQuery(String region, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(LegacyPolicyBreachCycle item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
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

    public List<LegacyPolicyBreachCycle> apply(List<LegacyPolicyBreachCycle> items) {
        List<LegacyPolicyBreachCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
