package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects payment schedule batches. Empty fields match all. */
public record PaymentScheduleBatchQuery(String category, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(PaymentScheduleBatch item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getCeiling() < minCeiling) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PaymentScheduleBatch> apply(List<PaymentScheduleBatch> items) {
        List<PaymentScheduleBatch> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
