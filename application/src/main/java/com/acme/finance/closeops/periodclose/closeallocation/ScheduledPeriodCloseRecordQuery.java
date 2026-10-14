package com.acme.finance.closeops.periodclose.closeallocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled period close records. Empty fields match all. */
public record ScheduledPeriodCloseRecordQuery(String label, double minRate, List<String> statuses, int limit) {
    public boolean matches(ScheduledPeriodCloseRecord item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledPeriodCloseRecord> apply(List<ScheduledPeriodCloseRecord> items) {
        List<ScheduledPeriodCloseRecord> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
