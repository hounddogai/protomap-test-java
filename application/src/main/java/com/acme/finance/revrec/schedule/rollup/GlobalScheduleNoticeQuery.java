package com.acme.finance.revrec.schedule.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global schedule notices. Empty fields match all. */
public record GlobalScheduleNoticeQuery(String title, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(GlobalScheduleNotice item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalScheduleNotice> apply(List<GlobalScheduleNotice> items) {
        List<GlobalScheduleNotice> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
