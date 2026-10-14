package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback tax lot budgets. Empty fields match all. */
public record FallbackTaxLotBudgetQuery(String label, double minRate, List<String> statuses, int limit) {
    public boolean matches(FallbackTaxLotBudget item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackTaxLotBudget> apply(List<FallbackTaxLotBudget> items) {
        List<FallbackTaxLotBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
