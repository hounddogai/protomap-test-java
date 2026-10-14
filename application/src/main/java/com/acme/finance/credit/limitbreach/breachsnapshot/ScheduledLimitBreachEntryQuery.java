package com.acme.finance.credit.limitbreach.breachsnapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled limit breach entries. Empty fields match all. */
public record ScheduledLimitBreachEntryQuery(String title, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(ScheduledLimitBreachEntry item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledLimitBreachEntry> apply(List<ScheduledLimitBreachEntry> items) {
        List<ScheduledLimitBreachEntry> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
