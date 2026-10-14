package com.acme.finance.closeops.reconciliation.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects reconciliation windows. Empty fields match all. */
public record ReconciliationWindowQuery(String label, double minBudget, List<String> statuses, int limit) {
    public boolean matches(ReconciliationWindow item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getBudget() < minBudget) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ReconciliationWindow> apply(List<ReconciliationWindow> items) {
        List<ReconciliationWindow> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
