package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending forecast slots. Empty fields match all. */
public record PendingForecastSlotQuery(String segment, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(PendingForecastSlot item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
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

    public List<PendingForecastSlot> apply(List<PendingForecastSlot> items) {
        List<PendingForecastSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
