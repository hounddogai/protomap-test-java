package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched reconciliation requests. Empty fields match all. */
public record BatchedReconciliationRequestQuery(String unit, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(BatchedReconciliationRequest item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getTaxRate() < minTaxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedReconciliationRequest> apply(List<BatchedReconciliationRequest> items) {
        List<BatchedReconciliationRequest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
