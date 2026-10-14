package com.acme.finance.spendctl.purchasecard.cardtier;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback purchase card tiers. Empty fields match all. */
public record FallbackPurchaseCardTierQuery(String unit, double minApprovalLimit, List<String> statuses, int limit) {
    public boolean matches(FallbackPurchaseCardTier item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getApprovalLimit() < minApprovalLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackPurchaseCardTier> apply(List<FallbackPurchaseCardTier> items) {
        List<FallbackPurchaseCardTier> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
