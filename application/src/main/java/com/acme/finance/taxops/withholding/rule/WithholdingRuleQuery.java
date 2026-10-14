package com.acme.finance.taxops.withholding.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects withholding rules. Empty fields match all. */
public record WithholdingRuleQuery(String unit, double minApprovalLimit, List<String> statuses, int limit) {
    public boolean matches(WithholdingRule item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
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

    public List<WithholdingRule> apply(List<WithholdingRule> items) {
        List<WithholdingRule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
