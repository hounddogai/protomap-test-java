package com.acme.finance.investor.distribution.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal distribution budgets. Empty fields match all. */
public record SeasonalDistributionBudgetQuery(String region, double minMargin, List<String> statuses, int limit) {
    public boolean matches(SeasonalDistributionBudget item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalDistributionBudget> apply(List<SeasonalDistributionBudget> items) {
        List<SeasonalDistributionBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
