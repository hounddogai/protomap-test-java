package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive purchase card exceptions. Empty fields match all. */
public record AdaptivePurchaseCardExceptionQuery(String name, double minThreshold, List<String> statuses, int limit) {
    public boolean matches(AdaptivePurchaseCardException item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getThreshold() < minThreshold) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptivePurchaseCardException> apply(List<AdaptivePurchaseCardException> items) {
        List<AdaptivePurchaseCardException> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
