package com.acme.finance.spendctl.purchasecard.schedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects purchase card mappings. Empty fields match all. */
public record PurchaseCardMappingQuery(String label, int minLimit, List<String> statuses, int limit) {
    public boolean matches(PurchaseCardMapping item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PurchaseCardMapping> apply(List<PurchaseCardMapping> items) {
        List<PurchaseCardMapping> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
