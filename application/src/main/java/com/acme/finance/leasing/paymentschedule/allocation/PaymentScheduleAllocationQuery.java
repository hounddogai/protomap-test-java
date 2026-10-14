package com.acme.finance.leasing.paymentschedule.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects payment schedule allocations. Empty fields match all. */
public record PaymentScheduleAllocationQuery(String unit, double minRatio, List<String> statuses, int limit) {
    public boolean matches(PaymentScheduleAllocation item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getRatio() < minRatio) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PaymentScheduleAllocation> apply(List<PaymentScheduleAllocation> items) {
        List<PaymentScheduleAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
