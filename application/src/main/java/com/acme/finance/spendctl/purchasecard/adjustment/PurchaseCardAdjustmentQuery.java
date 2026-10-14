package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects purchase card adjustments. Empty fields match all. */
public record PurchaseCardAdjustmentQuery(String name, double minWeight, List<String> statuses, int limit) {
    public boolean matches(PurchaseCardAdjustment item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getWeight() < minWeight) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PurchaseCardAdjustment> apply(List<PurchaseCardAdjustment> items) {
        List<PurchaseCardAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
