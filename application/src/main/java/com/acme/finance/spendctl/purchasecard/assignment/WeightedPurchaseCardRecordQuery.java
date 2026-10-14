package com.acme.finance.spendctl.purchasecard.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted purchase card records. Empty fields match all. */
public record WeightedPurchaseCardRecordQuery(String category, int minPriority, List<String> statuses, int limit) {
    public boolean matches(WeightedPurchaseCardRecord item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedPurchaseCardRecord> apply(List<WeightedPurchaseCardRecord> items) {
        List<WeightedPurchaseCardRecord> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
