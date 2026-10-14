package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual renewal schedules. Empty fields match all. */
public record ManualRenewalScheduleQuery(String locale, double minWeight, List<String> statuses, int limit) {
    public boolean matches(ManualRenewalSchedule item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getWeight() < minWeight) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualRenewalSchedule> apply(List<ManualRenewalSchedule> items) {
        List<ManualRenewalSchedule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
