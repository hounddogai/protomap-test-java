package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects purchase card windows. Empty fields match all. */
public record PurchaseCardWindowQuery(String title, int minRevision, List<String> statuses, int limit) {
    public boolean matches(PurchaseCardWindow item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PurchaseCardWindow> apply(List<PurchaseCardWindow> items) {
        List<PurchaseCardWindow> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
