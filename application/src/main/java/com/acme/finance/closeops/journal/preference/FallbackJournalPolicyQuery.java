package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback journal policies. Empty fields match all. */
public record FallbackJournalPolicyQuery(String unit, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(FallbackJournalPolicy item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getCeiling() < minCeiling) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackJournalPolicy> apply(List<FallbackJournalPolicy> items) {
        List<FallbackJournalPolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
