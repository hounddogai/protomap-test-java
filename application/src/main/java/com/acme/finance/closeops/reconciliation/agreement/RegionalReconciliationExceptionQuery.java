package com.acme.finance.closeops.reconciliation.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional reconciliation exceptions. Empty fields match all. */
public record RegionalReconciliationExceptionQuery(String name, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(RegionalReconciliationException item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getExpiresAt() < minExpiresAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalReconciliationException> apply(List<RegionalReconciliationException> items) {
        List<RegionalReconciliationException> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
