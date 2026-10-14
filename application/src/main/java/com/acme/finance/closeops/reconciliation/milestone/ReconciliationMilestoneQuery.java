package com.acme.finance.closeops.reconciliation.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects reconciliation milestones. Empty fields match all. */
public record ReconciliationMilestoneQuery(String category, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(ReconciliationMilestone item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ReconciliationMilestone> apply(List<ReconciliationMilestone> items) {
        List<ReconciliationMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
