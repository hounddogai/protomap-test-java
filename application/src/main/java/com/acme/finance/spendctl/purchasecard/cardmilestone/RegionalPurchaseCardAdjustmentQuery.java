package com.acme.finance.spendctl.purchasecard.cardmilestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional purchase card adjustments. Empty fields match all. */
public record RegionalPurchaseCardAdjustmentQuery(String label, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(RegionalPurchaseCardAdjustment item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getCeiling() < minCeiling) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalPurchaseCardAdjustment> apply(List<RegionalPurchaseCardAdjustment> items) {
        List<RegionalPurchaseCardAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
