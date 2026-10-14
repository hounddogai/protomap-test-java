package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary vendor spend budgets. Empty fields match all. */
public record PrimaryVendorSpendBudgetQuery(String name, int minBatchSize, List<String> statuses, int limit) {
    public boolean matches(PrimaryVendorSpendBudget item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getBatchSize() < minBatchSize) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryVendorSpendBudget> apply(List<PrimaryVendorSpendBudget> items) {
        List<PrimaryVendorSpendBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
