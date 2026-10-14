package com.acme.finance.closeops.reconciliation.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects reconciliation cycles. Empty fields match all. */
public record ReconciliationCycleQuery(String title, int minSequence, List<String> statuses, int limit) {
    public boolean matches(ReconciliationCycle item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getSequence() < minSequence) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ReconciliationCycle> apply(List<ReconciliationCycle> items) {
        List<ReconciliationCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
