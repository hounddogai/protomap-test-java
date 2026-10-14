package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal sweep groups. Empty fields match all. */
public record SeasonalSweepGroupQuery(String name, int minBookingDate, List<String> statuses, int limit) {
    public boolean matches(SeasonalSweepGroup item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getBookingDate() < minBookingDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalSweepGroup> apply(List<SeasonalSweepGroup> items) {
        List<SeasonalSweepGroup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
