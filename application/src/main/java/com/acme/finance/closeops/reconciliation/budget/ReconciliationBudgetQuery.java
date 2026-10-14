package com.acme.finance.closeops.reconciliation.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects reconciliation budgets. Empty fields match all. */
public record ReconciliationBudgetQuery(String title, int minRevision, List<String> statuses, int limit) {
    public boolean matches(ReconciliationBudget item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ReconciliationBudget> apply(List<ReconciliationBudget> items) {
        List<ReconciliationBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
