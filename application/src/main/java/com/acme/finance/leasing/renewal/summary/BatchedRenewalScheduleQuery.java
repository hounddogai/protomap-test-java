package com.acme.finance.leasing.renewal.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched renewal schedules. Empty fields match all. */
public record BatchedRenewalScheduleQuery(String name, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(BatchedRenewalSchedule item) {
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

    public List<BatchedRenewalSchedule> apply(List<BatchedRenewalSchedule> items) {
        List<BatchedRenewalSchedule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
