package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered purchase card exceptions. Empty fields match all. */
public record TieredPurchaseCardExceptionQuery(String label, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(TieredPurchaseCardException item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredPurchaseCardException> apply(List<TieredPurchaseCardException> items) {
        List<TieredPurchaseCardException> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
