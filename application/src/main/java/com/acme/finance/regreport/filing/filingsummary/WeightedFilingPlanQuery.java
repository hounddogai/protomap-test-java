package com.acme.finance.regreport.filing.filingsummary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted filing plans. Empty fields match all. */
public record WeightedFilingPlanQuery(String category, double minMargin, List<String> statuses, int limit) {
    public boolean matches(WeightedFilingPlan item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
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

    public List<WeightedFilingPlan> apply(List<WeightedFilingPlan> items) {
        List<WeightedFilingPlan> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
