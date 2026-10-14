package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted journal preferences. Empty fields match all. */
public record WeightedJournalPreferenceQuery(String name, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(WeightedJournalPreference item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedJournalPreference> apply(List<WeightedJournalPreference> items) {
        List<WeightedJournalPreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
