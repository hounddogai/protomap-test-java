package com.acme.finance.revrec.schedule.schedulenotice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict schedule notices. Empty fields match all. */
public record StrictScheduleNoticeQuery(String source, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(StrictScheduleNotice item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictScheduleNotice> apply(List<StrictScheduleNotice> items) {
        List<StrictScheduleNotice> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
