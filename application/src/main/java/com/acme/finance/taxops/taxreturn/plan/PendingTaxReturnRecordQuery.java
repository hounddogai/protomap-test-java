package com.acme.finance.taxops.taxreturn.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending tax return records. Empty fields match all. */
public record PendingTaxReturnRecordQuery(String title, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(PendingTaxReturnRecord item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<PendingTaxReturnRecord> apply(List<PendingTaxReturnRecord> items) {
        List<PendingTaxReturnRecord> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
