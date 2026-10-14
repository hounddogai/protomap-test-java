package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary accrual assignments. Empty fields match all. */
public record PrimaryAccrualAssignmentQuery(String title, int minBatchSize, List<String> statuses, int limit) {
    public boolean matches(PrimaryAccrualAssignment item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getBatchSize() < minBatchSize) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryAccrualAssignment> apply(List<PrimaryAccrualAssignment> items) {
        List<PrimaryAccrualAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
