package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual reconciliation baselines. Empty fields match all. */
public record ManualReconciliationBaselineQuery(String category, double minMargin, List<String> statuses, int limit) {
    public boolean matches(ManualReconciliationBaseline item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualReconciliationBaseline> apply(List<ManualReconciliationBaseline> items) {
        List<ManualReconciliationBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
