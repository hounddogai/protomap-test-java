package com.acme.finance.spendctl.purchasecard.cardquota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global purchase card quotas. Empty fields match all. */
public record GlobalPurchaseCardQuotaQuery(String name, double minBudget, List<String> statuses, int limit) {
    public boolean matches(GlobalPurchaseCardQuota item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<GlobalPurchaseCardQuota> apply(List<GlobalPurchaseCardQuota> items) {
        List<GlobalPurchaseCardQuota> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
