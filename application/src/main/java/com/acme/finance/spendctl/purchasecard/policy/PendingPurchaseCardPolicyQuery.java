package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending purchase card policies. Empty fields match all. */
public record PendingPurchaseCardPolicyQuery(String label, int minCreatedAt, List<String> statuses, int limit) {
    public boolean matches(PendingPurchaseCardPolicy item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getCreatedAt() < minCreatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingPurchaseCardPolicy> apply(List<PendingPurchaseCardPolicy> items) {
        List<PendingPurchaseCardPolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
