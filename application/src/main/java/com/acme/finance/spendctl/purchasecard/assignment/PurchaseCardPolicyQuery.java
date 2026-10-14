package com.acme.finance.spendctl.purchasecard.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects purchase card policies. Empty fields match all. */
public record PurchaseCardPolicyQuery(String category, double minBudget, List<String> statuses, int limit) {
    public boolean matches(PurchaseCardPolicy item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getBudget() < minBudget) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PurchaseCardPolicy> apply(List<PurchaseCardPolicy> items) {
        List<PurchaseCardPolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
