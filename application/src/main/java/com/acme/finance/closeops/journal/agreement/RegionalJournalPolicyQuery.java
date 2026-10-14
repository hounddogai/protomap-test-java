package com.acme.finance.closeops.journal.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional journal policies. Empty fields match all. */
public record RegionalJournalPolicyQuery(String country, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(RegionalJournalPolicy item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getAttempts() < minAttempts) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalJournalPolicy> apply(List<RegionalJournalPolicy> items) {
        List<RegionalJournalPolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
