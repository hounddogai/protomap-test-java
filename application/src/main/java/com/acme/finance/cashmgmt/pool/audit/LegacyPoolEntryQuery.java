package com.acme.finance.cashmgmt.pool.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy pool entries. Empty fields match all. */
public record LegacyPoolEntryQuery(String label, int minDurationMinutes, List<String> statuses, int limit) {
    public boolean matches(LegacyPoolEntry item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getDurationMinutes() < minDurationMinutes) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyPoolEntry> apply(List<LegacyPoolEntry> items) {
        List<LegacyPoolEntry> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
