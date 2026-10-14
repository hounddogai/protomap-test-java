package com.acme.finance.closeops.periodclose.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending period close claims. Empty fields match all. */
public record PendingPeriodCloseClaimQuery(String title, double minApprovalLimit, List<String> statuses, int limit) {
    public boolean matches(PendingPeriodCloseClaim item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getApprovalLimit() < minApprovalLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingPeriodCloseClaim> apply(List<PendingPeriodCloseClaim> items) {
        List<PendingPeriodCloseClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
