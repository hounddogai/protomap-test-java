package com.acme.finance.regreport.submission.submissionbudget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending submission budgets. Empty fields match all. */
public record PendingSubmissionBudgetQuery(String label, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(PendingSubmissionBudget item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingSubmissionBudget> apply(List<PendingSubmissionBudget> items) {
        List<PendingSubmissionBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
