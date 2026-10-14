package com.acme.finance.cashmgmt.bankstatement.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional bank statement reviews. Empty fields match all. */
public record RegionalBankStatementReviewQuery(String locale, int minPriority, List<String> statuses, int limit) {
    public boolean matches(RegionalBankStatementReview item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalBankStatementReview> apply(List<RegionalBankStatementReview> items) {
        List<RegionalBankStatementReview> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
