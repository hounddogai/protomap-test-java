package com.acme.finance.leasing.paymentschedule.group;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects payment schedule ledgers. Empty fields match all. */
public record PaymentScheduleLedgerQuery(String category, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(PaymentScheduleLedger item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getCapacity() < minCapacity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PaymentScheduleLedger> apply(List<PaymentScheduleLedger> items) {
        List<PaymentScheduleLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
