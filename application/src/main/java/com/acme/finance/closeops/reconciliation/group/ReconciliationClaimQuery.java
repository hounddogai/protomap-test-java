package com.acme.finance.closeops.reconciliation.group;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects reconciliation claims. Empty fields match all. */
public record ReconciliationClaimQuery(String label, int minRetries, List<String> statuses, int limit) {
    public boolean matches(ReconciliationClaim item) {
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

    public List<ReconciliationClaim> apply(List<ReconciliationClaim> items) {
        List<ReconciliationClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
