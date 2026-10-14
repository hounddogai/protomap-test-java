package com.acme.finance.closeops.periodclose.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects period close assignments. Empty fields match all. */
public record PeriodCloseAssignmentQuery(String label, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(PeriodCloseAssignment item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<PeriodCloseAssignment> apply(List<PeriodCloseAssignment> items) {
        List<PeriodCloseAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
