package com.acme.finance.spendctl.purchasecard.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary purchase card snapshots. Empty fields match all. */
public record PrimaryPurchaseCardSnapshotQuery(String name, double minMargin, List<String> statuses, int limit) {
    public boolean matches(PrimaryPurchaseCardSnapshot item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryPurchaseCardSnapshot> apply(List<PrimaryPurchaseCardSnapshot> items) {
        List<PrimaryPurchaseCardSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
