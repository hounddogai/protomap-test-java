package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy amortization policies. Empty fields match all. */
public record LegacyAmortizationPolicyQuery(String label, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(LegacyAmortizationPolicy item) {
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

    public List<LegacyAmortizationPolicy> apply(List<LegacyAmortizationPolicy> items) {
        List<LegacyAmortizationPolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
