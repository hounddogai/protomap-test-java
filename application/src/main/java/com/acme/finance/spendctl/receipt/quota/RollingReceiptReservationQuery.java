package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling receipt reservations. Empty fields match all. */
public record RollingReceiptReservationQuery(String title, double minAmount, List<String> statuses, int limit) {
    public boolean matches(RollingReceiptReservation item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getAmount() < minAmount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingReceiptReservation> apply(List<RollingReceiptReservation> items) {
        List<RollingReceiptReservation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
