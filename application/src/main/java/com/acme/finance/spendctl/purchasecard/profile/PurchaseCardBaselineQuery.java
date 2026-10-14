package com.acme.finance.spendctl.purchasecard.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects purchase card baselines. Empty fields match all. */
public record PurchaseCardBaselineQuery(String unit, double minMargin, List<String> statuses, int limit) {
    public boolean matches(PurchaseCardBaseline item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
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

    public List<PurchaseCardBaseline> apply(List<PurchaseCardBaseline> items) {
        List<PurchaseCardBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
