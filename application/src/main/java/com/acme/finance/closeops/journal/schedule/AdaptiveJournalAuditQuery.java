package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive journal audits. Empty fields match all. */
public record AdaptiveJournalAuditQuery(String country, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(AdaptiveJournalAudit item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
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

    public List<AdaptiveJournalAudit> apply(List<AdaptiveJournalAudit> items) {
        List<AdaptiveJournalAudit> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
