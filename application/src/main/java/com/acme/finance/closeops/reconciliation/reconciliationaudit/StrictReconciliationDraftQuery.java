package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict reconciliation drafts. Empty fields match all. */
public record StrictReconciliationDraftQuery(String title, double minRatio, List<String> statuses, int limit) {
    public boolean matches(StrictReconciliationDraft item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getRatio() < minRatio) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictReconciliationDraft> apply(List<StrictReconciliationDraft> items) {
        List<StrictReconciliationDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
