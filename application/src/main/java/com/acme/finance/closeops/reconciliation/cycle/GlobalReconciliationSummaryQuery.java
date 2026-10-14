package com.acme.finance.closeops.reconciliation.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global reconciliation summaries. Empty fields match all. */
public record GlobalReconciliationSummaryQuery(String unit, double minExposure, List<String> statuses, int limit) {
    public boolean matches(GlobalReconciliationSummary item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getExposure() < minExposure) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalReconciliationSummary> apply(List<GlobalReconciliationSummary> items) {
        List<GlobalReconciliationSummary> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
