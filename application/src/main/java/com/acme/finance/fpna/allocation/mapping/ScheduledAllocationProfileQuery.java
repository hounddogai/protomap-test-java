package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled allocation profiles. Empty fields match all. */
public record ScheduledAllocationProfileQuery(String label, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(ScheduledAllocationProfile item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getFloorValue() < minFloorValue) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledAllocationProfile> apply(List<ScheduledAllocationProfile> items) {
        List<ScheduledAllocationProfile> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
