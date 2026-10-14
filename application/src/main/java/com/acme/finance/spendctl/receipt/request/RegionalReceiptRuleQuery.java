package com.acme.finance.spendctl.receipt.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional receipt rules. Empty fields match all. */
public record RegionalReceiptRuleQuery(String title, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(RegionalReceiptRule item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getAttempts() < minAttempts) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalReceiptRule> apply(List<RegionalReceiptRule> items) {
        List<RegionalReceiptRule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
