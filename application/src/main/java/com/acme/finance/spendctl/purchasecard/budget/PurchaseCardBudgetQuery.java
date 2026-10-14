package com.acme.finance.spendctl.purchasecard.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects purchase card budgets. Empty fields match all. */
public record PurchaseCardBudgetQuery(String source, double minRate, List<String> statuses, int limit) {
    public boolean matches(PurchaseCardBudget item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PurchaseCardBudget> apply(List<PurchaseCardBudget> items) {
        List<PurchaseCardBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
