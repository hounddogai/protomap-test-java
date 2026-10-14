package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual purchase card slots. Empty fields match all. */
public record ManualPurchaseCardSlotQuery(String label, int minBookingDate, List<String> statuses, int limit) {
    public boolean matches(ManualPurchaseCardSlot item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<ManualPurchaseCardSlot> apply(List<ManualPurchaseCardSlot> items) {
        List<ManualPurchaseCardSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
