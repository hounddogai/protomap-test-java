package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending journal audits. Empty fields match all. */
public record PendingJournalAuditQuery(String name, double minThreshold, List<String> statuses, int limit) {
    public boolean matches(PendingJournalAudit item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getThreshold() < minThreshold) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingJournalAudit> apply(List<PendingJournalAudit> items) {
        List<PendingJournalAudit> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
