package com.acme.finance.closeops.journal.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional journal drafts. Empty fields match all. */
public record RegionalJournalDraftQuery(String channel, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(RegionalJournalDraft item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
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

    public List<RegionalJournalDraft> apply(List<RegionalJournalDraft> items) {
        List<RegionalJournalDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
