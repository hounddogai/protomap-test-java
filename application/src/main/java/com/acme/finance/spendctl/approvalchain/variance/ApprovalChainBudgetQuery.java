package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects approval chain budgets. Empty fields match all. */
public record ApprovalChainBudgetQuery(String title, double minCost, List<String> statuses, int limit) {
    public boolean matches(ApprovalChainBudget item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getCost() < minCost) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ApprovalChainBudget> apply(List<ApprovalChainBudget> items) {
        List<ApprovalChainBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
