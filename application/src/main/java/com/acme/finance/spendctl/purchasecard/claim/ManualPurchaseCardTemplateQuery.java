package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual purchase card templates. Empty fields match all. */
public record ManualPurchaseCardTemplateQuery(String label, double minApprovalLimit, List<String> statuses, int limit) {
    public boolean matches(ManualPurchaseCardTemplate item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<ManualPurchaseCardTemplate> apply(List<ManualPurchaseCardTemplate> items) {
        List<ManualPurchaseCardTemplate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
