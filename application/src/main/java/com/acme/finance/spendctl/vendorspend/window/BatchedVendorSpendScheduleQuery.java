package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched vendor spend schedules. Empty fields match all. */
public record BatchedVendorSpendScheduleQuery(String name, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(BatchedVendorSpendSchedule item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedVendorSpendSchedule> apply(List<BatchedVendorSpendSchedule> items) {
        List<BatchedVendorSpendSchedule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
