package com.acme.finance.spendctl.receipt.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy receipt reservations. Empty fields match all. */
public record LegacyReceiptReservationQuery(String label, double minCost, List<String> statuses, int limit) {
    public boolean matches(LegacyReceiptReservation item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getCost() < minCost) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyReceiptReservation> apply(List<LegacyReceiptReservation> items) {
        List<LegacyReceiptReservation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
