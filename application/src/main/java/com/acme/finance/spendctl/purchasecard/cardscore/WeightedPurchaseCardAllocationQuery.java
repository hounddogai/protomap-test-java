package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted purchase card allocations. Empty fields match all. */
public record WeightedPurchaseCardAllocationQuery(String label, double minMargin, List<String> statuses, int limit) {
    public boolean matches(WeightedPurchaseCardAllocation item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedPurchaseCardAllocation> apply(List<WeightedPurchaseCardAllocation> items) {
        List<WeightedPurchaseCardAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
