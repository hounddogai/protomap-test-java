package com.acme.finance.revrec.schedule.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict schedule slots. Empty fields match all. */
public record StrictScheduleSlotQuery(String title, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(StrictScheduleSlot item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getEndsAt() < minEndsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictScheduleSlot> apply(List<StrictScheduleSlot> items) {
        List<StrictScheduleSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
