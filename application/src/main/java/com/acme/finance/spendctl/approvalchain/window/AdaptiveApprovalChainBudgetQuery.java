package com.acme.finance.spendctl.approvalchain.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive approval chain budgets. Empty fields match all. */
public record AdaptiveApprovalChainBudgetQuery(
        String category,
        double minInterestRate,
        List<String> statuses,
        int limit) {
    public boolean matches(AdaptiveApprovalChainBudget item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveApprovalChainBudget> apply(List<AdaptiveApprovalChainBudget> items) {
        List<AdaptiveApprovalChainBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
