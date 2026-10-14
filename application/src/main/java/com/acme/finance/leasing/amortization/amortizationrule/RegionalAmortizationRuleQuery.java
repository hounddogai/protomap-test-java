package com.acme.finance.leasing.amortization.amortizationrule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional amortization rules. Empty fields match all. */
public record RegionalAmortizationRuleQuery(String label, double minApprovalLimit, List<String> statuses, int limit) {
    public boolean matches(RegionalAmortizationRule item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<RegionalAmortizationRule> apply(List<RegionalAmortizationRule> items) {
        List<RegionalAmortizationRule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
