package com.acme.finance.spendctl.policybreach.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient policy breach assignments. Empty fields match all. */
public record LenientPolicyBreachAssignmentQuery(String label, int minLimit, List<String> statuses, int limit) {
    public boolean matches(LenientPolicyBreachAssignment item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientPolicyBreachAssignment> apply(List<LenientPolicyBreachAssignment> items) {
        List<LenientPolicyBreachAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
