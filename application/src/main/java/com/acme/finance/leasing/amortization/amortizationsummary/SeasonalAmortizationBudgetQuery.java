package com.acme.finance.leasing.amortization.amortizationsummary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal amortization budgets. Empty fields match all. */
public record SeasonalAmortizationBudgetQuery(String title, double minApprovalLimit, List<String> statuses, int limit) {
    public boolean matches(SeasonalAmortizationBudget item) {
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

    public List<SeasonalAmortizationBudget> apply(List<SeasonalAmortizationBudget> items) {
        List<SeasonalAmortizationBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
