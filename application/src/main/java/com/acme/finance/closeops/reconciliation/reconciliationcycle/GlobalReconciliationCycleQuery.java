package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global reconciliation cycles. Empty fields match all. */
public record GlobalReconciliationCycleQuery(String name, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(GlobalReconciliationCycle item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getGraceDays() < minGraceDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalReconciliationCycle> apply(List<GlobalReconciliationCycle> items) {
        List<GlobalReconciliationCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
