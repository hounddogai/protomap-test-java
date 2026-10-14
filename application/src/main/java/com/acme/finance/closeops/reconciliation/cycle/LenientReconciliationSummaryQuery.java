package com.acme.finance.closeops.reconciliation.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient reconciliation summaries. Empty fields match all. */
public record LenientReconciliationSummaryQuery(String label, int minRetries, List<String> statuses, int limit) {
    public boolean matches(LenientReconciliationSummary item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientReconciliationSummary> apply(List<LenientReconciliationSummary> items) {
        List<LenientReconciliationSummary> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
