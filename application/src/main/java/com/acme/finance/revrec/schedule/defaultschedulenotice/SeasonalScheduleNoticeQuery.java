package com.acme.finance.revrec.schedule.defaultschedulenotice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal schedule notices. Empty fields match all. */
public record SeasonalScheduleNoticeQuery(String category, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(SeasonalScheduleNotice item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getWindowDays() < minWindowDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalScheduleNotice> apply(List<SeasonalScheduleNotice> items) {
        List<SeasonalScheduleNotice> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
