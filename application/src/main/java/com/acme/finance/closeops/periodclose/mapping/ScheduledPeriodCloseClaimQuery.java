package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled period close claims. Empty fields match all. */
public record ScheduledPeriodCloseClaimQuery(String source, double minRate, List<String> statuses, int limit) {
    public boolean matches(ScheduledPeriodCloseClaim item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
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

    public List<ScheduledPeriodCloseClaim> apply(List<ScheduledPeriodCloseClaim> items) {
        List<ScheduledPeriodCloseClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
