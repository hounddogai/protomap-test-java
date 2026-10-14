package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects accrual records. Empty fields match all. */
public record AccrualRecordQuery(String title, double minScore, List<String> statuses, int limit) {
    public boolean matches(AccrualRecord item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AccrualRecord> apply(List<AccrualRecord> items) {
        List<AccrualRecord> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
