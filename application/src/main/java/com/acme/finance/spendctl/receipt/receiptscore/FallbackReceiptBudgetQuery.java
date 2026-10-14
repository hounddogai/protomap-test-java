package com.acme.finance.spendctl.receipt.receiptscore;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback receipt budgets. Empty fields match all. */
public record FallbackReceiptBudgetQuery(String label, int minLimit, List<String> statuses, int limit) {
    public boolean matches(FallbackReceiptBudget item) {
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

    public List<FallbackReceiptBudget> apply(List<FallbackReceiptBudget> items) {
        List<FallbackReceiptBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
