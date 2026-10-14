package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects receipt schedules. Empty fields match all. */
public record ReceiptScheduleQuery(String name, int minVersion, List<String> statuses, int limit) {
    public boolean matches(ReceiptSchedule item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ReceiptSchedule> apply(List<ReceiptSchedule> items) {
        List<ReceiptSchedule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
