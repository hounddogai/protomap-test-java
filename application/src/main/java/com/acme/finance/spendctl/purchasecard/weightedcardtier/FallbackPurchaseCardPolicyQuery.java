package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback purchase card policies. Empty fields match all. */
public record FallbackPurchaseCardPolicyQuery(String name, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(FallbackPurchaseCardPolicy item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackPurchaseCardPolicy> apply(List<FallbackPurchaseCardPolicy> items) {
        List<FallbackPurchaseCardPolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
