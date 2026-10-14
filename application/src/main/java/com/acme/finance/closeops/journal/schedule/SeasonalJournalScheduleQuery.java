package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal journal schedules. Empty fields match all. */
public record SeasonalJournalScheduleQuery(String name, int minRetries, List<String> statuses, int limit) {
    public boolean matches(SeasonalJournalSchedule item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalJournalSchedule> apply(List<SeasonalJournalSchedule> items) {
        List<SeasonalJournalSchedule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
