package com.acme.finance.revrec.performanceobligation.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects performance obligation budgets. Empty fields match all. */
public record PerformanceObligationBudgetQuery(String locale, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(PerformanceObligationBudget item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PerformanceObligationBudget> apply(List<PerformanceObligationBudget> items) {
        List<PerformanceObligationBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
