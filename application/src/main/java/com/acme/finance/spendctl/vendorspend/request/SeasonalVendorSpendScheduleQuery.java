package com.acme.finance.spendctl.vendorspend.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal vendor spend schedules. Empty fields match all. */
public record SeasonalVendorSpendScheduleQuery(String name, double minApprovalLimit, List<String> statuses, int limit) {
    public boolean matches(SeasonalVendorSpendSchedule item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getApprovalLimit() < minApprovalLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalVendorSpendSchedule> apply(List<SeasonalVendorSpendSchedule> items) {
        List<SeasonalVendorSpendSchedule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
