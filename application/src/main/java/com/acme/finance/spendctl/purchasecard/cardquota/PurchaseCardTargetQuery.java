package com.acme.finance.spendctl.purchasecard.cardquota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects purchase card targets. Empty fields match all. */
public record PurchaseCardTargetQuery(String region, int minBookingDate, List<String> statuses, int limit) {
    public boolean matches(PurchaseCardTarget item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getBookingDate() < minBookingDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PurchaseCardTarget> apply(List<PurchaseCardTarget> items) {
        List<PurchaseCardTarget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
