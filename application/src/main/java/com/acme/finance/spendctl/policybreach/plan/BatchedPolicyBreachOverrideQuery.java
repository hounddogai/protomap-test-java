package com.acme.finance.spendctl.policybreach.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched policy breach overrides. Empty fields match all. */
public record BatchedPolicyBreachOverrideQuery(String title, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(BatchedPolicyBreachOverride item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedPolicyBreachOverride> apply(List<BatchedPolicyBreachOverride> items) {
        List<BatchedPolicyBreachOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
