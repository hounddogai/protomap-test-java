package com.acme.finance.closeops.journal.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending journal digests. Empty fields match all. */
public record PendingJournalDigestQuery(String category, int minBookingDate, List<String> statuses, int limit) {
    public boolean matches(PendingJournalDigest item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getBookingDate() < minBookingDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingJournalDigest> apply(List<PendingJournalDigest> items) {
        List<PendingJournalDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
