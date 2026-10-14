package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled limit breach segments. Empty fields match all. */
public record ScheduledLimitBreachSegmentQuery(String name, int minRevision, List<String> statuses, int limit) {
    public boolean matches(ScheduledLimitBreachSegment item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledLimitBreachSegment> apply(List<ScheduledLimitBreachSegment> items) {
        List<ScheduledLimitBreachSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
