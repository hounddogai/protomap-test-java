package com.acme.finance.taxops.taxreturn.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled tax return records. Empty fields match all. */
public record ScheduledTaxReturnRecordQuery(String title, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(ScheduledTaxReturnRecord item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getExpiresAt() < minExpiresAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledTaxReturnRecord> apply(List<ScheduledTaxReturnRecord> items) {
        List<ScheduledTaxReturnRecord> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
