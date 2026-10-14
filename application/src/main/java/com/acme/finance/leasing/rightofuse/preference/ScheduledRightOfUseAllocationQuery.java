package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled right of use allocations. Empty fields match all. */
public record ScheduledRightOfUseAllocationQuery(String title, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(ScheduledRightOfUseAllocation item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getGraceDays() < minGraceDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledRightOfUseAllocation> apply(List<ScheduledRightOfUseAllocation> items) {
        List<ScheduledRightOfUseAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
