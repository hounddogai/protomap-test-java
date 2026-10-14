package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict renewal schedules. Empty fields match all. */
public record StrictRenewalScheduleQuery(String label, int minLimit, List<String> statuses, int limit) {
    public boolean matches(StrictRenewalSchedule item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<StrictRenewalSchedule> apply(List<StrictRenewalSchedule> items) {
        List<StrictRenewalSchedule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
