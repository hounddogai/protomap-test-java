package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual policy breach rules. Empty fields match all. */
public record ManualPolicyBreachRuleQuery(String title, double minApprovalLimit, List<String> statuses, int limit) {
    public boolean matches(ManualPolicyBreachRule item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getApprovalLimit() < minApprovalLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualPolicyBreachRule> apply(List<ManualPolicyBreachRule> items) {
        List<ManualPolicyBreachRule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
