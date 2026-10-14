package com.acme.finance.regreport.submission.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered submission budgets. Empty fields match all. */
public record TieredSubmissionBudgetQuery(String segment, double minAmount, List<String> statuses, int limit) {
    public boolean matches(TieredSubmissionBudget item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getAmount() < minAmount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredSubmissionBudget> apply(List<TieredSubmissionBudget> items) {
        List<TieredSubmissionBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
