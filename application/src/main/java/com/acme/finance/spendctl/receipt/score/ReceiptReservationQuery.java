package com.acme.finance.spendctl.receipt.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects receipt reservations. Empty fields match all. */
public record ReceiptReservationQuery(String name, int minLimit, List<String> statuses, int limit) {
    public boolean matches(ReceiptReservation item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<ReceiptReservation> apply(List<ReceiptReservation> items) {
        List<ReceiptReservation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
