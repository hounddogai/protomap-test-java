package com.acme.finance.closeops.journal.journalpreference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict journal preferences. Empty fields match all. */
public record StrictJournalPreferenceQuery(String unit, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(StrictJournalPreference item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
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

    public List<StrictJournalPreference> apply(List<StrictJournalPreference> items) {
        List<StrictJournalPreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
