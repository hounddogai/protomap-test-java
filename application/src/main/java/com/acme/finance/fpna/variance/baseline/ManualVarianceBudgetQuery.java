package com.acme.finance.fpna.variance.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual variance budgets. Empty fields match all. */
public record ManualVarianceBudgetQuery(String label, double minRate, List<String> statuses, int limit) {
    public boolean matches(ManualVarianceBudget item) {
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

    public List<ManualVarianceBudget> apply(List<ManualVarianceBudget> items) {
        List<ManualVarianceBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
