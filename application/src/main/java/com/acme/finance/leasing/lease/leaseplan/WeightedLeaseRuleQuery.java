package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted lease rules. Empty fields match all. */
public record WeightedLeaseRuleQuery(String locale, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(WeightedLeaseRule item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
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

    public List<WeightedLeaseRule> apply(List<WeightedLeaseRule> items) {
        List<WeightedLeaseRule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
