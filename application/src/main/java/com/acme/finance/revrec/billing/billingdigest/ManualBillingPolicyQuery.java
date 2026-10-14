package com.acme.finance.revrec.billing.billingdigest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual billing policies. Empty fields match all. */
public record ManualBillingPolicyQuery(String title, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(ManualBillingPolicy item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<ManualBillingPolicy> apply(List<ManualBillingPolicy> items) {
        List<ManualBillingPolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
