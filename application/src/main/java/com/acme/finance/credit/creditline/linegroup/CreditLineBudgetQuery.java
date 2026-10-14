package com.acme.finance.credit.creditline.linegroup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects credit line budgets. Empty fields match all. */
public record CreditLineBudgetQuery(String title, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(CreditLineBudget item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getEndsAt() < minEndsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CreditLineBudget> apply(List<CreditLineBudget> items) {
        List<CreditLineBudget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
