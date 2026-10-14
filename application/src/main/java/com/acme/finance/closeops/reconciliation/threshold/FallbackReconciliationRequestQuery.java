package com.acme.finance.closeops.reconciliation.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback reconciliation requests. Empty fields match all. */
public record FallbackReconciliationRequestQuery(String source, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(FallbackReconciliationRequest item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackReconciliationRequest> apply(List<FallbackReconciliationRequest> items) {
        List<FallbackReconciliationRequest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
